package mt._51_sequential_merge_sort;

import java.util.Random;

class Mergesort {
	private int[] nums;
	private int[] tempArray;
	
	public Mergesort(int[] nums) {
		this.nums = nums;
		tempArray = new int[nums.length];
	}
	
	// divide
	public void mergesort(int low, int high) {
		// base condition
		if (low >= high)
			return;
		
		int middle = (high+low)/2;
		// recursion calls
		mergesort(low, middle);
		mergesort(middle+1, high);
		merge(low, middle, high);
	}
	
	// conquer
	public void merge(int low, int middle, int high) {
		for (int i=low; i<=high; i++) {
			tempArray[i] = nums[i];
		}
		
		int i = low;
		int j = middle+1;
		int k = low;
		
		while (i<=middle && j<=high) {
			if (tempArray[i] <= tempArray[j]) {
				nums[k] = tempArray[i];
				i++;
			}
			else {
				nums[k] = tempArray[j];
				j++;
			}
			k++;
		}
		
		while (i <= middle) {
			nums[k] = tempArray[i];
			i++;
			k++;
		}

		while (j <= high) {
			nums[k] = tempArray[j];
			j++;
			k++;
		}
	}
}

public class App {

	public static void main(String[] args) {
		int[] nums = new int[20];
		Random random = new Random();
		for (int i=0; i<nums.length; i++) {
			nums[i] = random.nextInt(100);
			System.out.print(nums[i] + " ");
		}

		Mergesort mergesort = new Mergesort(nums);
		mergesort.mergesort(0, nums.length-1);
		
		System.out.println();
		for (int i=0; i<nums.length; i++) {
			System.out.print(nums[i] + " ");
		}

		System.out.println();
		System.out.println(isSorted(nums));
	}

	public static boolean isSorted(int[] nums) {
		for (int i=0; i<nums.length-1; i++) {
			if (nums[i] > nums[i+1])
				return false;
		}
		return true;
	}
}
