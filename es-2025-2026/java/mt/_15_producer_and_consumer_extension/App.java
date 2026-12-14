
package mt._15_producer_and_consumer_extension;

/**
 * Notifies a thread that is waiting for a condition that the condition has 
 * occurred. This is a method of the Object class and must be called from 
 * within a synchronized method or block. Interestingly enough, just 
 * like the synchronized method, the wait and notify mechanism is 
 * available from every object in the Java system.
 * 
 * Simple as it is, it resumes the biggest challenge in parallel 
 * computing - the sharing of a single resource by multiple processes. 
 */

import java.util.List;
import java.util.ArrayList;

class Processor {

	private List<Integer> list = new ArrayList<>();
	private final int LIMIT = 5;
	private final int BOTTOM = 0;
	private int value = 0;
	
	public void producer() throws InterruptedException {
		synchronized (this) {
			while(true) {
				if (list.size() == LIMIT) {
					System.out.println("Waiting for removing items from the list...");
					wait(); // last operation in the thread
				} else { // not required
					System.out.println("Adding: " + value);
					list.add(value);
					value++;
					notify(); // notify the other thread
				}
				Thread.sleep(500);				
			}
		}
	}

	public void consumer() throws InterruptedException {
		synchronized (this) {
			while (true) {
				if (list.size() == BOTTOM) {
					System.out.println("Waiting for adding items to the list...");
					wait(); // last operation in the thread
				} else {
					System.out.println("Removed: " + list.remove(--value));
					notify(); // notify the other thread
				}
				Thread.sleep(500);
			}
		}
	}
}

public class App {
	public static void main(String[] args) {
		
		Processor processor = new Processor();
		
		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					processor.producer();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					processor.consumer();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		t1.start();
		t2.start();
	}
}
