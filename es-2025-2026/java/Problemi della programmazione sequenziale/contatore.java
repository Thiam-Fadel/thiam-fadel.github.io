public class contatore {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        @SuppressWarnings("unused")
        int contatore = 0;
        int[] conta = new int[10000000];
        for (int i = 0; i < conta.length; i++) {
            conta[i] = i;
            contatore++;
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Tempo totale: "  + ((endTime - startTime) / 1000.0) + " secondi)");
    }
}
