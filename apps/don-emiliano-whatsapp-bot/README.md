# Don Emiliano WhatsApp Bot

Keyword auto-replies using the official WhatsApp Cloud API. No runtime dependencies (TypeScript, Node 22.18+).

## Setup

1. Create an app with the WhatsApp product at https://developers.facebook.com.
2. `cp .env.example .env` and fill in the values.
3. `pnpm start`
4. Expose the port over public HTTPS (a tunnel for testing, a server for production).
5. In Meta > WhatsApp > Configuration, set the callback URL to `https://<domain>/webhook`,
   enter the verify token and subscribe to the `messages` field.

Edit keywords and business data in `src/replies.ts`; the menu is in `src/menu.json`. Run tests with `pnpm test` and type checks with `pnpm typecheck`.
