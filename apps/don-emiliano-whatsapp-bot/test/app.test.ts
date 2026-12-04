import assert from 'node:assert/strict';
import { createHmac } from 'node:crypto';
import { after, before, test } from 'node:test';
import type { AddressInfo } from 'node:net';
import { createApp } from '../src/app.ts';
import { findReply } from '../src/replies.ts';

const env = { WHATSAPP_VERIFY_TOKEN: 'verify', WHATSAPP_APP_SECRET: 'secret' };
const sent: { to: string }[] = [];
const app = createApp(env, (async (_url, options) => {
  sent.push(JSON.parse(String(options?.body)));
  return new Response();
}) as typeof fetch);
let base: string;

before(async () => {
  await new Promise<void>((resolve) => app.listen(0, resolve));
  base = `http://localhost:${(app.address() as AddressInfo).port}/webhook`;
});
after(() => app.close());

const post = (body: string, signature: string) =>
  fetch(base, { method: 'POST', body, headers: { 'x-hub-signature-256': signature } });

test('matches keywords ignoring accents and case', () => {
  assert.match(findReply('¿Cuál es el MENÚ?')!, /PORCIONES/);
  assert.match(findReply('Hola, ¿su horario?')!, /horario de atención/);
  assert.equal(findReply('cartagena'), null);
});

test('describes the requested dish', () => {
  assert.match(findReply('que contiene el 1/4 de chicharrón')!, /S\/ 35\.00\nAcompañado con camote/);
  assert.match(findReply('frappe de fresa')!, /FRAPPE DE 12[\s\S]*FRAPPE DE 16/);
  assert.match(findReply('tienen jugo de piña?')!, /no disponible/);
});

test('treats a web order as an order, not a question', () => {
  const order = '*Tu orden*\n\nProductos Seleccionados:\n * PAN UNIDAD: S/.2';
  assert.match(findReply(order)!, /Recibimos tu pedido/);
});

test('verifies the webhook', async () => {
  const query = '?hub.mode=subscribe&hub.challenge=123&hub.verify_token=';
  assert.equal(await (await fetch(`${base}${query}verify`)).text(), '123');
  assert.equal((await fetch(`${base}${query}wrong`)).status, 403);
});

test('rejects an invalid signature', async () => {
  assert.equal((await post('{}', 'sha256=bad')).status, 401);
});

test('replies once to a redelivered message', async () => {
  const message = { id: 'a', from: '51999999999', type: 'text', text: { body: 'horario' } };
  const body = JSON.stringify({ entry: [{ changes: [{ value: { messages: [message] } }] }] });
  const signature = `sha256=${createHmac('sha256', 'secret').update(body).digest('hex')}`;
  await post(body, signature);
  await post(body, signature);
  await new Promise((resolve) => setTimeout(resolve, 50));
  assert.equal(sent.length, 1);
  assert.equal(sent[0].to, message.from);
});
