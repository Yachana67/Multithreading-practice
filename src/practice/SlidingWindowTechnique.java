package practice;

public class SlidingWindowTechnique {

	public static void main(String[] args) {

		// Brute force approach
		// 0 1 2 3 4
		int[] nums = { 4, 3, 6, 3, 2 };

		int maxSum = Integer.MIN_VALUE;
		int k = 3;
		int startIndex = 0;

		for (int i = 0; i < nums.length; i++) {

			int currSum = 0;
			for (int j = i; j < k; j++) {
				currSum += nums[j];
			}
			maxSum = Math.max(maxSum, currSum);
			if (currSum > maxSum) {
				startIndex = i;
			}

		}
		for (int i = startIndex; i < startIndex + k; i++) {
			System.out.println(nums[i] + " ");
		}
		System.out.println("max sum is " + maxSum);
		int[] num = { 4, 3, 6, 3, 2 };
		// Sliding window Technique
		int windowSum = 0;
		int maxxSum = 0;
		int n = 3;
		for (int i = 0; i < n; i++) {
			windowSum += nums[i];
		}
		maxxSum = windowSum;

		for (int end = n; end < nums.length; end++) {
			windowSum += nums[end] - nums[end - n];
			maxxSum = Math.max(maxxSum, windowSum);
		}
		System.out.println("max sum is " + maxxSum);
	}

}
