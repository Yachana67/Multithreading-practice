package practice;

//First negative number in every window of size K
public class SlidingWindowQ1 {
	public static void main(String[] args) {

		int[] nums = { -4, 5, 6, -7, 0 };

		int k = 3;

		int[] result = new int[k];

		for (int i = 0; i < nums.length; i++) {
			for (int j = 0; j < k; j++) {
				if (nums[i] < 0) {
					result[i] = nums[i];
					break;
				}

			}
		}

	}
}
