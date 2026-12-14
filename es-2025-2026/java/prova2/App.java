package prova2;

import java.util.Random;

class SequentialSum {
	int sum(int[] nums) {
		int total = 0;
		for (int i=0; i<nums.length; i++) {
			total += nums[i];
		}
		return total;
	}
}

class ParallelWorker extends Thread {
	int[] nums;
	int low;
	int high;
	int partialSum = 0;
	public ParallelWorker(int[] nums, int low, int high) {
		this.nums = nums;
		this.low = low;
		this.high = high;
	}
	public void run() {
		for (int i=low; i<high; i++) {
			partialSum += nums[i];
		}
	}
	public int getPartialSum() {
		return partialSum;
	}
}

class ParallelSum {
	int numberOfThreads;
	ParallelWorker[] parallelWorkers;
	public ParallelSum(int numberOfThreads) {
		this.numberOfThreads = numberOfThreads;
		parallelWorkers = new ParallelWorker[numberOfThreads];
	}
	public int sum(int[] nums) {
		int steps = nums.length/numberOfThreads;
		for (int i=0; i<numberOfThreads; i++) {
			parallelWorkers[i] = new ParallelWorker(nums, i*steps, (i+1)*steps);
			parallelWorkers[i].start();
		}
		for (int i=0; i<numberOfThreads; i++) {
			try {
				parallelWorkers[i].join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		int total = 0;
		for (int i=0; i<numberOfThreads; i++) {
			total += parallelWorkers[i].getPartialSum();
		}
		return total;
	}
}

public class App {
	public static void main(String[] args) {
		int[] nums = new int[100000000];
		Random random = new Random();
		for (int i=0; i<nums.length; i++) {
			nums[i] = random.nextInt(10);
		}
		SequentialSum sequentialSum = new SequentialSum();
		long start = System.currentTimeMillis();
		System.out.println("Sequential sum = " + sequentialSum.sum(nums));
		System.out.println("Elapsed time = " + 
				(System.currentTimeMillis() - start) + " ms");
		
		int numberOfThreads = Runtime.getRuntime().availableProcessors();
		System.out.println("Number of threads = " + numberOfThreads);
		ParallelSum parallelSum = new ParallelSum(numberOfThreads);
		start = System.currentTimeMillis();
		System.out.println("Parallel sum = " + parallelSum.sum(nums));
		System.out.println("Elapsed time = " + 
				(System.currentTimeMillis() - start) + " ms");
	}
}