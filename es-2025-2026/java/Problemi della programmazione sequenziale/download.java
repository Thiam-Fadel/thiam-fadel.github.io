public class download {

    public static class downloadfile {
        public void downloadFile (int file, int id) {
            System.out.println("Inizio download del file...");
            try {
            Thread.sleep(3000);
            } catch(InterruptedException e) {
                System.out.println("Download interrotto!");
                return;
            }
            System.out.println("Fine download file " + id + "!");
            }
    }
    public static void main (String[] args){

        long startTime = System.currentTimeMillis();
        for (int i = 0; i <= 5; i++) {
            new downloadfile().downloadFile(1, i);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Tempo totale: " + ((endTime - startTime) / 1000) + " secondi");




    }
}
    

