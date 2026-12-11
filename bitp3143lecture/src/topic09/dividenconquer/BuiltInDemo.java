package topic09.dividenconquer;

//BuiltInDemo.java
import java.util.Arrays;
import java.util.Random;
import java.util.stream.IntStream;

/**
 * This class uses two Java library features that apply divide-and-conquer
 * for us: Arrays.parallelSort and parallel streams.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class BuiltInDemo {

	/**
	 * Main entry point to the application.
	 *
	 * The method sorts one million random numbers with Arrays.parallelSort,
	 * then sums them and counts the even values with parallel streams.
	 *
	 * @param args - not used
	 */
	public static void main(String[] args) {

		// One million random values from 0 to 999, with a fixed seed (3).
		int[] data = new Random(3).ints(1_000_000, 0, 1_000).toArray();

		// Arrays.parallelSort splits, sorts and merges on several cores.
		// We sort a copy so the original data stays unsorted.
		int[] copy = data.clone();
		Arrays.parallelSort(copy);
		System.out.println("parallelSort first five: "
				+ Arrays.toString(Arrays.copyOf(copy, 5)));

		// parallel() turns the stream into a parallel stream.
		// asLongStream() avoids int overflow when summing.
		long total = IntStream.of(data).parallel().asLongStream().sum();

		// filter keeps only even values, then count() counts them.
		long evens = IntStream.of(data).parallel().filter(v -> v % 2 == 0).count();
		System.out.println("Parallel stream sum:  " + total);
		System.out.println("Even values counted:  " + evens);
	}
}
