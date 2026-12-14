package mt._59_parallel_most_divisors;

import java.time.Duration;
import java.time.Instant;

/**
 * This program finds an integer between 1 and N that has the largest number
 * of divisors. It prints out the maximum number of divisors and an integer that
 * has that many divisors.
 */

class ParallelMostDivisors {
	
	ParallelWorker[] parallelWorkers;
	int numOfThreads;
	int max = 1; // max number of divisors 
	int num = 1; // number with max divisors
	int N; // number of integers

	class ParallelWorker extends Thread {

		int begin, end;
		
		public ParallelWorker(int begin, int end) {
			this.begin = begin;
			this.end = end;
		}
		
		public void run() {
			int max = 1; // max number of divisors 
			int num = 1; // number with max divisors

			for (int i = begin; i <= end; i++) {
				int counter = 0;
				for (int j = 1; j <= (i/2); j++) 
					if (i % j == 0)
						counter++;
				if (counter > max) {
					max = counter;
					num = i;
				}
			}
			report(max, num); // report is visible inside this class because they are at the same level.
		}
	}
	
	public ParallelMostDivisors(int numOfThreads, int N) {
		this.numOfThreads = numOfThreads;
		this.N = N;
		parallelWorkers = new ParallelWorker[numOfThreads];
	}

	public void max() {

		// suppose nums.length % numOfThreads == 0 is true 
		int steps = N / numOfThreads;
		
		for (int i=0; i<numOfThreads; i++) {
			parallelWorkers[i] = new ParallelWorker(i*steps, (i+1)*steps);
			parallelWorkers[i].start();
		}

		try {
			for (ParallelWorker parallelWorker : parallelWorkers) {
				parallelWorker.join();
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public synchronized void report(int max, int num) {
		if (max > this.max)
			this.max = max;
		if (num > this.num)
			this.num = num;
	}
	
	public int getMax() {
		return max+1; // plus 1 means i/i in the internal for with j
	}

	public int getNum() {
		return num;
	}
}

public class PMD {
	public static void main(String[] args) {
		
		int numOfProcessors = Runtime.getRuntime().availableProcessors();
		System.out.println("Available processors = " + numOfProcessors);

		int N = 10000;
		ParallelMostDivisors pmd = new ParallelMostDivisors(numOfProcessors, N);
		Instant start = Instant.now();
		pmd.max();
		Instant finish = Instant.now();
		long timeElapsed = Duration.between(start, finish).toMillis();

		System.out.println("Among integers between 1 and " + N + ", ");
		System.out.println("the maximum number of divisors is " + pmd.getMax());
		System.out.println("The number with " + pmd.getMax() + " divisors is " + pmd.getNum());
		System.out.println("Elapsed time = " + timeElapsed + " ms");
	}
}
