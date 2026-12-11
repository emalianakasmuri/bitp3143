package topic09.dividenconquer;


/**
 * This class combines two sorted ranges that sit next to each other in one
 * array. It is shared by the sequential and the parallel merge sorts.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class Merger {

	/**
	 * This method merges the sorted ranges data[low..mid) and data[mid..high)
	 * into one sorted range. Each range includes low but not high (half-open).
	 *
	 * @param data the array that holds both sorted ranges
	 * @param temp a work array the same size as data
	 * @param low  the first index of the left range
	 * @param mid  the first index of the right range
	 * @param high one past the last index of the right range
	 */
	public static void merge(int[] data, int[] temp, int low, int mid, int high) {
		
		// left points to the next unread value in the left range.
		int left = low;
		
		// right points to the next unread value in the right range.
		int right = mid;
		
		// out points to the next free slot in temp.
		int out = low;

		// While both ranges still have values, copy the smaller front value.
		while (left < mid && right < high) {
			
			// Using <= keeps equal values in their original order.
			if (data[left] <= data[right]) {
				
				// Take the value from the left range.
				temp[out++] = data[left++];
			
			} else {
				
				// Take the value from the right range.
				temp[out++] = data[right++];
			}
		}

		// One range has run out. Copy what is left of the other.
		// Only one of these two loops will actually run.
		while (left < mid) {
			
			temp[out++] = data[left++];
		}
		
		while (right < high) {
			
			temp[out++] = data[right++];
		}

		// Copy the merged values from temp back into the same place in data.
		System.arraycopy(temp, low, data, low, high - low);
	}
}
