import java.util.Random;

class RicercaStringa {
    public static volatile boolean trovato = false;
    public static int conteggio = 0;

    public static void ricerca(String[] array, int start, int end, String target) {
        for (int i = start; i < end; i++) {
            if (trovato) return;

            if (array[i].equals(target)) {
                trovato = true;
                conteggio++;
                return;
            }
        }
    }
}

public class ricerca {
    public static String generaStringaCasuale(int lunghezza, Random rand) {
        StringBuilder sb = new StringBuilder(lunghezza);
        for (int i = 0; i < lunghezza; i++) {
            int tipo = rand.nextInt(3);
            char c;
            if (tipo == 0) {
                c = (char) (rand.nextInt(26) + 65);
            } else if (tipo == 1) {
                c = (char) (rand.nextInt(26) + 97);
            } else {
                c = (char) (rand.nextInt(10) + 48);
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int DIM = 1000000;
        String[] array = new String[DIM];
        Random rand = new Random();

        for (int i = 0; i < DIM; i++) {
            array[i] = generaStringaCasuale(5, rand);
        }

        String target = array[rand.nextInt(DIM)];
        System.out.println("Stringa da cercare: " + target);

        long startTime = System.currentTimeMillis();

        Thread t1 = new Thread(() -> {
            RicercaStringa.ricerca(array, 0, DIM / 2, target);
        });

        Thread t2 = new Thread(() -> {
            RicercaStringa.ricerca(array, DIM / 2, DIM, target);
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long endTime = System.currentTimeMillis();

        if (RicercaStringa.trovato) {
            System.out.println("Stringa trovata");
        } else {
            System.out.println("Stringa non trovata");
        }

        System.out.println("Occorrenze trovate: " + RicercaStringa.conteggio);
        System.out.println("Tempo impiegato: " + (endTime - startTime) + " ms");
    }
}