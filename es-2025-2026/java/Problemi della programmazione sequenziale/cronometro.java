import java.util.Scanner;


public class cronometro {
    @SuppressWarnings({ "resource", "unused" })
    public static void main (String[] args) {
        Scanner scanner = new Scanner (System.in);
        for (int i = 0; i < 100; i++) {
            System.out.println("Il programma e' attivo da " + i + " secondi");
        }
        for ( int i = 0; i < 100; i++){
            System.out.println("Inserisci il tuo nome: ");
            String nome = scanner.nextLine();
    }
}
}