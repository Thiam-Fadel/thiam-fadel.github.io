package mt._14_producer_and_consumer;
class Processor {
	public void produce() throws InterruptedException {
		// intrinsic lock
		// it is possible synchronize also at method level
		synchronized (this) {
			System.out.println("We are in the producer method...");
			wait(); // last operation in this thread
				  // wait is a method of the Object class
			System.out.println("Again producer method...");
		}
	}

	public void consume() throws InterruptedException {
		synchronized (this) {
			System.out.println("Consumer method...");
			Thread.sleep(2000);
			notify(); 
// notify the other thread after completing the block 
			// notifyAll(); // to notify other instanced of the thread
			
			Thread.sleep(3000); // produce() wakes up after this
			// because the code is synchronized on the same object
		}
	}
}

public class App {
	public static void main(String[] args) {

		Processor processor = new Processor();

		Thread t1 = new Thread(new Runnable() {
			public void run() {
				try {
					processor.produce();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});
		
		Thread t2 = new Thread(new Runnable() {
			public void run() {
				try {
					processor.consume();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		t1.start();
		t2.start();
	}
}
