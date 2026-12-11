package topic09.dividenconquer;

import java.util.concurrent.RecursiveTask;

/**
 * This class is a Fork/Join task that adds up the values in data[low..high).
 * It extends {@code RecursiveTask<Long>} because it returns a result, the sum.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class SumTask extends RecursiveTask<Long> {

	// Ranges at or below this size are summed with a plain loop.
	private static final int THRESHOLD = 10_000;

	// The shared array (read only) and this task's range.
	private final int[] data;
	private final int low;
	private final int high;

	/**
	 * Constructor
	 * Creates a task that sums data[low..high).
	 *
	 * @param data the shared array of values
	 * @param low  the first index of the range
	 * @param high one past the last index of the range
	 */
	public SumTask(int[] data, int low, int high) {
		
		this.data = data;
		this.low = low;
		this.high = high;
	}

	/**
	 * This method sums the task's range. The Fork/Join pool calls it to run
	 * the task. Large ranges are split into two subtasks; small ranges are
	 * summed with a loop.
	 *
	 * @return the sum of the values in data[low..high)
	 */
	@Override
	protected Long compute() {
		
		// Base case: the range is small, so sum it sequentially.
		if (high - low <= THRESHOLD) {
			
			long sum = 0;
			
			for (int i = low; i < high; i++) {
				
				sum += data[i];
			}
			return sum;
		}

		// Divide: split the range into two halves, one task each.
		int mid = (low + high) >>> 1;
		SumTask leftTask = new SumTask(data, low, mid);
		SumTask rightTask = new SumTask(data, mid, high);

		// Fork: run the left half asynchronously, possibly on another core.
		leftTask.fork();
		
		// Compute: work on the right half in this thread instead of waiting.
		long rightSum = rightTask.compute();
		
		// Join: wait for the left half and collect its result.
		long leftSum = leftTask.join();

		// Combine: add the two half-sums.
		return leftSum + rightSum;
	}
}