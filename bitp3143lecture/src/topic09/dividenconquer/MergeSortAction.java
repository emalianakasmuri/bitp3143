package topic09.dividenconquer;

//MergeSortAction.java
import java.util.Arrays;
import java.util.concurrent.RecursiveAction;

/**
 * This class is a Fork/Join task that sorts data[low..high) with parallel
 * merge sort. It extends RecursiveAction because it sorts in place and
 * returns nothing. It needs Merger.java in the same project.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class MergeSortAction extends RecursiveAction {

	// Ranges at or below this size are sorted sequentially.
	private static final int THRESHOLD = 8_192;

	// The shared arrays and this task's range.
	// Each task only touches its own range, so no lock is needed.
	private final int[] data;
	private final int[] temp;
	private final int low;
	private final int high;

	/**
	 * This method creates a task that sorts data[low..high).
	 *
	 * @param data the shared array to sort
	 * @param temp a shared work array the same size as data
	 * @param low  the first index of the range
	 * @param high one past the last index of the range
	 */
	public MergeSortAction(int[] data, int[] temp, int low, int high) {
		
		this.data = data;
		this.temp = temp;
		this.low = low;
		this.high = high;
	}

	/**
	 * This method sorts the task's range. The Fork/Join pool calls it to run
	 * the task. Large ranges are split and sorted in parallel, then merged;
	 * small ranges are sorted sequentially.
	 */
	@Override
	protected void compute() {
		
		// Base case: a small piece is sorted with the library's sequential sort.
		if (high - low <= THRESHOLD) {
			
			Arrays.sort(data, low, high);
			return;
		}

		// Divide: create one task for each half.
		int mid = (low + high) >>> 1;
		MergeSortAction left = new MergeSortAction(data, temp, low, mid);
		MergeSortAction right = new MergeSortAction(data, temp, mid, high);

		// Conquer: invokeAll forks one task, computes the other,
		// and waits until both halves are sorted.
		invokeAll(left, right);
		
		// Combine: merge the two sorted halves.
		Merger.merge(data, temp, low, mid, high);
	}
}
