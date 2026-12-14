import java.util.Random;

class RicercaNumero {
    public static volatile boolean trovato = false;
    public static int conteggio = 0;

    public static void ricerca(int[] array, int start, int end, int num) {
        for (int i = start; i < end; i++) {
            if (trovato) return;

            if (array[i] == num) {
                trovato = true;
                conteggio++;
                return;
            }
        }
    }
}

public class main {
    public static void main(String[] args) {

        int DIM = 10000000;
        int[] array = new int[DIM];
        Random rand = new Random();

        for (int i = 0; i < DIM; i++) {
            array[i] = rand.nextInt(1000);
        }

        int numDaCercare = rand.nextInt(1000);
        System.out.println("Numero da cercare: " + numDaCercare);

        long startTime = System.currentTimeMillis();

        Thread t1 = new Thread(() -> {
            RicercaNumero.ricerca(array, 0, DIM / 2, numDaCercare);
        });

        Thread t2 = new Thread(() -> {
            RicercaNumero.ricerca(array, DIM / 2, DIM, numDaCercare);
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

        if (RicercaNumero.trovato) {
            System.out.println("Numero trovato");
        } else {
            System.out.println("Numero non trovato");
        }

        System.out.println("Occorrenze trovate: " + RicercaNumero.conteggio);
        System.out.println("Tempo impiegato: " + (endTime - startTime) + " ms");
    }
}