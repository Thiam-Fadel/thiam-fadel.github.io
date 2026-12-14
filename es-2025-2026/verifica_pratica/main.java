import java.util.Random;
import java.util.Scanner;

class RicercaNumero {
    public static int maggiori = 0;
    public static int minori = 0;

    public static void ricerca(int[] array, int start, int end, int num) {
        int contaMaggiori = 0;
        int contaMinori = 0;

        for (int i = start; i < end; i++) {
            if (array[i] > num) {
                contaMaggiori++;
            } else if (array[i] < num) {
                contaMinori++;
            }
        }

        maggiori += contaMaggiori;
        minori += contaMinori;
    }
}

public class main {
    public static void main(String[] args) {

        int core = Runtime.getRuntime().availableProcessors();
        System.out.println("Numero di core: " + core);

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Inserisci DIM: ");
        int DIM = scanner.nextInt();

        System.out.print("Inserisci NMAX: ");
        int NMAX = scanner.nextInt();

        int[] array = new int[DIM];

        for (int i = 0; i < DIM; i++) {
            array[i] = random.nextInt(NMAX);
        }

        int numeroEstratto = random.nextInt(NMAX);
        System.out.println("Numero estratto: " + numeroEstratto);

        int maggiori = 0;
        int minori = 0;

        long start1 = System.currentTimeMillis();

        for (int i = 0; i < DIM; i++) {
            if (array[i] > numeroEstratto) {
                maggiori++;
            } else if (array[i] < numeroEstratto) {
                minori++;
            }
        }

        long end1 = System.currentTimeMillis();

        System.out.println("\nSEQUENZIALE");
        System.out.println("Maggiori: " + maggiori);
        System.out.println("Minori: " + minori);
        System.out.println("Uguali: " + (DIM - maggiori - minori));
        System.out.println("Tempo: " + (end1 - start1) + " ms");

        Thread[] threads = new Thread[core];

        long start2 = System.currentTimeMillis();

        for (int i = 0; i < core; i++) {
            int start = i * DIM / core;
            int end = (i + 1) * DIM / core;

            threads[i] = new Thread(() -> {
                RicercaNumero.ricerca(array, start, end, numeroEstratto);
            });

            threads[i].start();
        }

        for (int i = 0; i < core; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
            }
        }

        long end2 = System.currentTimeMillis();

        System.out.println("\nPARALLELO");
        System.out.println("Maggiori: " + RicercaNumero.maggiori);
        System.out.println("Minori: " + RicercaNumero.minori);
        System.out.println("Uguali: " + (DIM - RicercaNumero.maggiori - RicercaNumero.minori));
        System.out.println("Tempo: " + (end2 - start2) + " ms");

        scanner.close();
    }
}