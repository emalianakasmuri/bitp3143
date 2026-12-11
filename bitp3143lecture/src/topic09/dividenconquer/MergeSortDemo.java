package topic09.dividenconquer;

//MergeSortDemo.java
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;

/**
 * This class sorts two million numbers in parallel and checks the result.
 * It needs MergeSortAction.java and Merger.java in the same project.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class MergeSortDemo {

	/**
	 * Main entry point to the application.
	 *
	 * The method fills an array with two million random numbers, sorts it
	 * with parallel merge sort, and checks the result against a library sort.
	 *
	 * @param args - not used
	 */
	public static void main(String[] args) {

		// Fill the array with random values. The fixed seed (7) repeats each run.
		int size = 2_000_000;
		int[] data = new int[size];
		Random random = new Random(7);
		for (int i = 0; i < size; i++) {
			
			data[i] = random.nextInt(1_000_000);
		}
		
		// Show the first five values before sorting.
        // The array is too large to print in full.
        System.out.println("Before sorting: " + Arrays.toString(Arrays.copyOf(data, 5)));

		// Make a sorted copy with the library sort as the reference answer.
		int[] expected = data.clone();
		Arrays.sort(expected);

		// Run the parallel sort. All tasks share one temp array.
		int[] temp = new int[size];
		ForkJoinPool pool = ForkJoinPool.commonPool();
		pool.invoke(new MergeSortAction(data, temp, 0, size));

		// Compare element by element, then show the first five values.
		System.out.println("Sorted correctly: " + Arrays.equals(data, expected));
		System.out.println("First five: " + Arrays.toString(Arrays.copyOf(data, 5)));
	}
}
