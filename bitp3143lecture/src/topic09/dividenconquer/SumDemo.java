package topic09.dividenconquer;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;

/**
 * This class sums five million numbers sequentially and in parallel, then
 * compares the two results. It needs SumTask.java in the same project.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class SumDemo {

	/**
	 * Main entry point to the application.
	 *
	 * The method fills an array with five million random numbers, sums them
	 * sequentially and in parallel, and prints both sums so they can be compared.
	 *
	 * @param args - not used
	 */
	public static void main(String[] args) {
		
		// Fill the array with random values from 0 to 99.
		// The fixed seed (42) gives the same numbers on every run.
		int[] data = new int[5_000_000];
		Random random = new Random(42);
		for (int i = 0; i < data.length; i++) {
			
			data[i] = random.nextInt(100);
		}

		// Sequential sum: the correct answer to compare against.
		long sequentialSum = 0;
		for (int value : data) {
			
			sequentialSum += value;
		}

		// Parallel sum: hand the root task (the whole array) to the common pool.
		// invoke() waits until the whole task tree has finished.
		ForkJoinPool pool = ForkJoinPool.commonPool();
		long parallelSum = pool.invoke(new SumTask(data, 0, data.length));

		// The two sums must match. Parallelism depends on the machine.
		System.out.println("Sequential sum: " + sequentialSum);
		System.out.println("Parallel sum:   " + parallelSum);
		System.out.println("Pool parallelism: " + pool.getParallelism());
	}
}
