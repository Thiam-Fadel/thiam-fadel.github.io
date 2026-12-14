package prova;
public class Esercizio {
	private static volatile boolean terminated = false;
	private static int counter = 0;
	public static void main(String[] args) {
		
Thread t1 = new Thread(new Runnable() {
			@Override
			public void run() {
				while(!terminated) {
					counter++;
				}
			}
		});
		
t1.start();
		try {
			Thread.sleep(10);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		terminated = true;
		try {
			t1.join();
		} catch (InterruptedException e) {
	
			e.printStackTrace();
		}
		System.out.println("Counter = " + counter);
	}
}

