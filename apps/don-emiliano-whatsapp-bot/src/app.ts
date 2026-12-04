import { createHmac, timingSafeEqual } from 'node:crypto';
import { createServer } from 'node:http';
import { findReply } from './replies.ts';

const MAX_BODY_BYTES = 1_000_000;

type Env = Record<string, string | undefined>;

interface IncomingMessage {
  id: string;
  from: string;
  type: string;
  text?: { body: string };
}

interface WebhookPayload {
  entry?: { changes?: { value?: { messages?: IncomingMessage[] } }[] }[];
}

function isSignedByMeta(body: Buffer, signature: string, secret: string) {
  const expected = Buffer.from(`sha256=${createHmac('sha256', secret).update(body).digest('hex')}`);
  const received = Buffer.from(signature);
  return received.length === expected.length && timingSafeEqual(received, expected);
}

async function sendText(env: Env, to: string, text: string, fetchFn: typeof fetch) {
  const url = `https://graph.facebook.com/${env.WHATSAPP_API_VERSION}/${env.WHATSAPP_PHONE_NUMBER_ID}/messages`;
  const response = await fetchFn(url, {
    method: 'POST',
    headers: {
      Authorization: `Bearer ${env.WHATSAPP_ACCESS_TOKEN}`,
      'Content-Type': 'application/json',
    },
    body: JSON.stringify({ messaging_product: 'whatsapp', to, type: 'text', text: { body: text } }),
    signal: AbortSignal.timeout(10_000),
  });
  if (!response.ok) throw new Error(`WhatsApp API ${response.status}: ${await response.text()}`);
}

export function createApp(env: Env, fetchFn: typeof fetch = fetch) {
  // Meta redelivers webhooks; in-memory dedup is enough for a single instance.
  const seen = new Set<string>();

  async function handleMessage({ id, from, type, text }: IncomingMessage) {
    if (type !== 'text' || !text || seen.has(id)) return;
    seen.add(id);
    if (seen.size > 1000) seen.delete(seen.values().next().value!);

    const reply = findReply(text.body);
    if (reply) await sendText(env, from, reply, fetchFn);
  }

  return createServer(async (req, res) => {
    const end = (status: number, body = '') => {
      res.writeHead(status).end(body);
    };
    try {
      const url = new URL(req.url ?? '/', 'http://localhost');
      if (url.pathname !== '/webhook') return end(404);

      if (req.method === 'GET') {
        const params = url.searchParams;
        const valid =
          params.get('hub.mode') === 'subscribe' &&
          params.get('hub.verify_token') === env.WHATSAPP_VERIFY_TOKEN;
        return valid ? end(200, params.get('hub.challenge') ?? '') : end(403);
      }
      if (req.method !== 'POST') return end(405);

      const chunks: Buffer[] = [];
      let size = 0;
      for await (const chunk of req) {
        size += chunk.length;
        if (size > MAX_BODY_BYTES) return end(413);
        chunks.push(chunk);
      }
      const body = Buffer.concat(chunks);
      if (!isSignedByMeta(body, String(req.headers['x-hub-signature-256']), env.WHATSAPP_APP_SECRET ?? '')) {
        return end(401);
      }

      const payload: WebhookPayload = JSON.parse(body.toString());
      const messages = (payload.entry ?? [])
        .flatMap((entry) => entry.changes ?? [])
        .flatMap((change) => change.value?.messages ?? []);

      // Acknowledge first so a slow send does not trigger a redelivery.
      end(200);
      for (const message of messages) {
        await handleMessage(message).catch((error) => console.error(error));
      }
    } catch (error) {
      console.error(error);
      if (!res.headersSent) end(400);
    }
  });
}
