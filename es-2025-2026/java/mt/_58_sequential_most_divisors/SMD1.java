package mt._58_sequential_most_divisors;
import java.time.Duration;
import java.time.Instant;

public class SMD1 {
	public static void main(String[] args) {
	
		int num = 0; // number with max divisors
		int max = 0; // max number of divisors

		Instant start = Instant.now();

		for (int i = 1; i <= 10000; i++) {
			int counter=0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0) {
					counter++;
				}
			}
			if (max < counter) {
                max = counter;
                num = i;
			}
		}
		
		Instant finish = Instant.now();
		long elapsedTime = Duration.between(start, finish).toMillis();
		System.out.println("The number is: " + num);
		System.out.println("The max number of divisions is: " + max);
		System.out.println("Time elapsed: " + elapsedTime + " milliseconds");
	}
}
