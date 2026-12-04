import { readFileSync } from 'node:fs';

interface Product {
  id: number;
  name: string;
  description: string;
  category: string;
  price: number;
  isStockAvailable: boolean;
  options?: { name: string; values: string[] }[];
}

// Snapshot of don-emiliano-web/src/lib/products.json; update it when the menu changes.
const MENU: Product[] = JSON.parse(readFileSync(new URL('./menu.json', import.meta.url), 'utf8'));

// Values taken from the web footer and checkout.
const BUSINESS = {
  hours: 'Lunes a sábado, de 7:00 a. m. a 10:00 p. m.',
  address: 'Av. Túpac Amaru 1401, Lima',
  mapUrl: 'https://maps.google.com/?q=Av.+Túpac+Amaru+1401',
  deliveryFee: 5,
};

const normalize = (text: string) =>
  text
    .normalize('NFD')
    .replace(/\p{Diacritic}/gu, '')
    .toLowerCase()
    .replace(/[^a-z0-9]+/g, ' ')
    .trim();

const has = (message: string, ...phrases: string[]) => phrases.some((phrase) => message.includes(` ${phrase} `));

const line = (p: Product) =>
  `• ${p.name}: S/ ${p.price.toFixed(2)}${p.isStockAvailable ? '' : ' (no disponible)'}`;

const detail = (p: Product) =>
  [
    line(p),
    p.description,
    ...(p.options ?? []).map((o) => `${o.name}: ${o.values.join(', ')}`),
  ].join('\n');

const section = (category: string) =>
  [`*${category}*`, ...MENU.filter((p) => p.category === category).map(line)].join('\n');

const fullMenu = () =>
  ['Esta es nuestra carta:', ...new Set(MENU.map((p) => p.category))]
    .map((item, i) => (i === 0 ? item : section(item)))
    .join('\n\n') + '\n\nEscribe el nombre de un plato para ver qué contiene.';

// Ordered from most to least specific: the first group that matches wins.
const PRODUCT_ALIASES: [ids: number[], phrases: string[]][] = [
  [[4], ['1 8', 'octavo']],
  [[3], ['1 4', 'cuarto']],
  [[2], ['1 2', 'medio kilo', 'medio kg']],
  [[1], ['1 kg', '1kg', '1 kilo', 'un kilo']],
  [[5], ['relleno']],
  [[6], ['camote']],
  [[7], ['sarsa']],
  [[8], ['pan', 'panes']],
  [[15, 16], ['frappe', 'frappes', 'frape']],
  [[9], ['fresa']],
  [[10], ['especial']],
  [[11], ['surtido']],
  [[12], ['papaya']],
  [[13], ['pina']],
  [[14], ['limonada']],
  [[17], ['patasca']],
  [[18], ['cafe']],
];

const CATEGORY_ALIASES: [category: string, phrases: string[]][] = [
  ['PORCIONES', ['chicharron', 'chicharrones', 'porciones']],
  ['GUARNICIONES', ['guarnicion', 'guarniciones']],
  ['JUGOS', ['jugo', 'jugos']],
  ['CALDOS', ['caldo', 'caldos']],
  ['BEBIDAS CALIENTES', ['bebidas calientes']],
];

export function findReply(text: string): string | null {
  const message = ` ${normalize(text)} `;

  // Orders built by the web checkout: a person must confirm them.
  if (has(message, 'tu orden') && has(message, 'productos seleccionados')) {
    return '¡Gracias! Recibimos tu pedido. En un momento te atendemos para confirmarlo.';
  }

  if (has(message, 'horario', 'horarios', 'atienden', 'abren', 'cierran', 'abierto')) {
    return `Nuestro horario de atención: ${BUSINESS.hours}`;
  }
  if (has(message, 'direccion', 'ubicacion', 'ubicados', 'donde estan', 'donde quedan')) {
    return `Estamos en ${BUSINESS.address}.\n${BUSINESS.mapUrl}`;
  }
  if (has(message, 'delivery', 'envio', 'reparto')) {
    return `Sí hacemos delivery. El costo de envío es S/ ${BUSINESS.deliveryFee.toFixed(2)}.`;
  }

  const alias = PRODUCT_ALIASES.find(([, phrases]) => has(message, ...phrases));
  if (alias) return MENU.filter((p) => alias[0].includes(p.id)).map(detail).join('\n\n');

  const category = CATEGORY_ALIASES.find(([, phrases]) => has(message, ...phrases));
  if (category) {
    const items = MENU.filter((p) => p.category === category[0]);
    return `${items.map(detail).join('\n\n')}`;
  }

  if (has(message, 'carta', 'menu', 'precios', 'platos')) return fullMenu();

  if (has(message, 'hola', 'buenas', 'buenos dias')) {
    return '¡Hola! Gracias por escribir a Don Emiliano. Puedes preguntar por la *carta*, un plato, el *horario*, la *dirección* o el *delivery*.';
  }

  return null;
}
