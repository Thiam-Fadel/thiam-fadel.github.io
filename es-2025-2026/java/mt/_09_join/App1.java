
/**
 * The main process executes the System.out.println("Task finished."); 
 * instruction before the t1.start() and t2.start() related threads are completed.
 * In order for the main process to wait the conclusion of the other threads
 * you have to use a join method.
 * With the join methods the main process wait for the conclusion
 * of the t1 and t2 threads.
 * 
 * Join method also blocks from starting other threads;
 *  
 */

package mt._09_join;

class Runner11 extends Thread {
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Runner1: "+i);
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class Runner22 extends Thread {
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println("Runner2: "+i);
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class App1 {
	public static void main(String[] args) {
		Runner11 t1 = new Runner11();
		Runner22 t2 = new Runner22();
		t1.start();
		t2.start();

		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Task finished.");		
	}
}

