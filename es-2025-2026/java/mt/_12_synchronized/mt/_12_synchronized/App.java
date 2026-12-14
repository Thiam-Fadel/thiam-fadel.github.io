package mt._12_synchronized;

public class App {
	
	private static int counter = 0;
	private static int N = 1000000;

	public static void main(String[] args) {

		// Thread by passing Runnable inline
		Thread t1 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i=0; i<N; ++i)
					++counter;
			} 
		});
		
		Thread t2 = new Thread(new Runnable() {
			
			@Override
			public void run() {
				for (int i=0; i<N; ++i)
					++counter;
			} 
		});
		
		t1.start();
		t2.start();
		
		// I have to wait for completion of increments otherwise
		// I get an initial value of the counter
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println(counter);
}
}
