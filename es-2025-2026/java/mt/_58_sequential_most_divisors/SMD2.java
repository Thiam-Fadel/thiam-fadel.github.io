
package mt._58_sequential_most_divisors;

import java.time.Duration;
import java.time.Instant;

/**
 * This program finds an integer between 1 and N that has the largest number
 * of integer divisors. It prints out the maximum number of divisors and an integer that
 * has that many divisors.
 */

public class SMD2 {
	
	private int max = 1; // max number of divisors 
	private int num = 1; // number with max divisors
	
	public void getMostDivisors(int N) {
		for (int i = 2; i <= N; i++) {
			int counter = 0;
			for (int j = 1; j <= (i/2); j++) 
				if (i % j == 0)
					counter++;
			if (counter > max) {
				max = counter;
				num = i;
			}
		}
	}
	
	public static void main(String[] args) {

		SMD2 md = new SMD2();
		
		int N = 10000;
		
		Instant start = Instant.now();
		md.getMostDivisors(N);
		Instant finish = Instant.now();
		long timeElapsed = Duration.between(start, finish).toMillis();

		System.out.println("Among integers between 1 and " + N + ", ");
		System.out.println("the maximum number of divisors is "+(md.max+1));
		System.out.println("A number with " + md.max + " divisors is " + md.num);
		
		System.out.println("Elapsed time = " + timeElapsed/1000.0);
	}
}
