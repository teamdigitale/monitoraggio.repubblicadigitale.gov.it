import { BachecaCardI } from '../components/CardShowcase/cardShowcase';

/**
 * Sorgente dati della Bacheca.
 *
 * TODO: sostituire con la soluzione definitiva (in fase di sviluppo).
 * Per ora restituisce contenuti di esempio, utili alla demo, cosi' da
 * mostrare la struttura del carosello in home. Il contratto da mantenere
 * e' `getBachecaItems(limit)` -> `BachecaCardI[]`.
 */
const DEMO_ITEMS: BachecaCardI[] = [
  {
    id: '1',
    title: 'Contenuto di esempio',
    description: 'Anteprima di una scheda della Bacheca.',
    category_label: 'Annunci',
    entity: 'Repubblica Digitale',
    date: '2026-12-01',
  },
  {
    id: '2',
    title: 'Contenuto di esempio',
    description: 'Anteprima di una scheda della Bacheca.',
    category_label: 'Eventi',
    entity: 'Repubblica Digitale',
    date: '2026-12-05',
    highlighted: true,
  },
  {
    id: '3',
    title: 'Contenuto di esempio',
    description: 'Anteprima di una scheda della Bacheca.',
    category_label: 'Formazione',
    entity: 'Repubblica Digitale',
    date: '2026-12-10',
  },
];

export const getBachecaItems = async (
  limit: number
): Promise<BachecaCardI[]> => DEMO_ITEMS.slice(0, limit);
