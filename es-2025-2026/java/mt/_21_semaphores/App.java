
package mt._21_semaphores;

import java.util.concurrent.Semaphore;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

enum Downloader { // Singleton Pattern
	INSTANCE;
	
	private Semaphore semaphore = new Semaphore(3, true);
	
	public void downloadData() {
		try {
			semaphore.acquire();
			System.out.println("Downloading data...");
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		} finally {
			semaphore.release();
		}
	}
}

public class App {
	public static void main(String[] strings) {
		
		ExecutorService executorService = Executors.newCachedThreadPool();
		
		for (int i=0; i<12; i++) {
			executorService.execute(new Runnable() {
				public void run() {
					Downloader.INSTANCE.downloadData();
				}
			});
		}
	}
}
