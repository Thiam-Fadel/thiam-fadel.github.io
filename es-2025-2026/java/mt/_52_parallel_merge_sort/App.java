package mt._52_parallel_merge_sort;
import java.util.Random;

class Mergesort {

	private int[] nums;
	private int[] tempArray;
	
	public Mergesort(int[] nums) {
		this.nums = nums;
		tempArray = new int[nums.length];
	}

	// overloading
	public void mergesort(int low, int high, int numberOfThreads) {
		
		if (numberOfThreads <= 1) {
			mergesort(low, high);
			return;
		}
		
		int middle = (low + high) / 2;

		Thread leftThread = new Thread() {
			public void run() {
				mergesort(low, middle, numberOfThreads / 2);
			}
		};
		
		Thread rightThread = new Thread() {
			public void run() {
				mergesort(middle+1, high, numberOfThreads / 2);
			}
		};
		
		leftThread.start();
		rightThread.start();
		
		try {
			leftThread.join();
			rightThread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		merge(low, middle, high);
	}
	

	public void mergesort(int low, int high) {
		if (low >= high) {
			return;
		}
		int middle = (low + high) / 2;
		mergesort(low, middle);
		mergesort(middle + 1, high);
		merge(low, middle, high);
	}
	
	private void merge(int low, int middle, int high) {
		// use tempArray for the comparisons	
		for (int i=low; i<=high; i++) {
			tempArray[i] = nums[i];
		}
		
		int i = low;
		int j = middle + 1;
		int k = low;
		
		// Copy the smallest values from either the left or the right
		// side back to the original array
		while ((i <= middle) && (j <= high)) {
			if (tempArray[i] <= tempArray[j]) {
				nums[k] = tempArray[i];
				i++;
			} else {
				nums[k] = tempArray[j];
				j++;
			}
			k++;
		}

		while (i <= middle) {
			nums[k] = tempArray[i];
			k++;
			i++;
		}
		
		while (j <= high) {
			nums[k] = tempArray[j];
			k++;
			j++;
		}
	}
	
	public void showResult() {
		for (int i=0; i < nums.length; i++) {
			System.out.print(nums[i] + " ");
		}
	}

	public boolean isSorted() {
		for (int i=0; i<nums.length-1; i++) {
			if (nums[i] > nums[i+1]) {
				return false;
			}
		}
		return true;
	}
}

public class App {

	public static void main(String[] args) {
	
		final int N = 10000000; 
		int[] a = new int[N];
		int[] b = new int[a.length];
		Random random = new Random();
		for (int i=0; i<a.length; i++) {
			a[i] = random.nextInt(100);
			b[i] = a[i];
		}
		
		long begin = System.currentTimeMillis();
		Mergesort mergesort = new Mergesort(a);
		mergesort.mergesort(0, a.length-1);
		long end = System.currentTimeMillis();
		System.out.println("Sequential: " + (end - begin) + " ms");
		if (mergesort.isSorted()) { 
			System.out.println("Is sorted");
		}
		else {
			System.out.println("Is not sorted");
		}
		
		int numberOfThreads = Runtime.getRuntime().availableProcessors();
		System.out.println("Number of processors: " + numberOfThreads);
		begin = System.currentTimeMillis();
		Mergesort parallelMergesort = new Mergesort(b);
		parallelMergesort.mergesort(0, b.length-1, numberOfThreads);
		end = System.currentTimeMillis();
		System.out.println("Parallel: " + (end - begin) + " ms");
		if (parallelMergesort.isSorted()) { 
			System.out.println("Is sorted");
		}
		else {
			System.out.println("Is not sorted");
		}
	}
}
