package topic09.dividenconquer;

import java.util.Arrays;

/**
 * This class sorts an array with merge sort on a single thread.
 * It needs Merger.java in the same project.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class SequentialMergeSort {

	/**
	 * This method sorts the whole array. It is the entry point that callers use.
	 *
	 * @param data the array to sort
	 */
	public static void sort(int[] data) {
		
		// Create the work array once and share it with every recursive call,
		// instead of creating a new array at each level.
		int[] temp = new int[data.length];
		
		// Start with the whole range, [0, length).
		sort(data, temp, 0, data.length);
	}

	/**
	 * This method recursively sorts data[low..high). It is private because
	 * callers only need the simple sort(int[] data) method.
	 *
	 * @param data the array to sort
	 * @param temp a work array the same size as data
	 * @param low  the first index of the range
	 * @param high one past the last index of the range
	 */
	private static void sort(int[] data, int[] temp, int low, int high) {
		
		// Base case: a range of 0 or 1 element is already sorted.
		if (high - low < 2) {
			return;
		}
		
		// Divide: find the middle index.
		int mid = (low + high) >>> 1;
		
		// Conquer: sort the left half, then the right half.
		sort(data, temp, low, mid);
		sort(data, temp, mid, high);
		
		// Combine: merge the two sorted halves.
		Merger.merge(data, temp, low, mid, high);
	}

	/**
     * Main entry point to the application.
     *
     * The method sorts eight sample numbers with merge sort and prints
     * the sorted array.
     *
     * @param args - not used
     */
	public static void main(String[] args) {
		
		// Sample data
		int[] data = {38, 27, 43, 3, 9, 82, 10, 15};
		System.out.print("Original sequence > ");
		System.out.println(Arrays.toString(data));
		
		// Sort data
		sort(data);
		
		// Expected output: [3, 9, 10, 15, 27, 38, 43, 82]
		System.out.print("After merge sort > ");
		System.out.println(Arrays.toString(data));
	}
}
