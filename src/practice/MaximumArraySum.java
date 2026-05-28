package practice;

//maximum subarray mean contagious
public class MaximumArraySum {
	public static void main(String[] args) {

		int[] nums = { 4, 3, 6, 3, 2 };


		// printing all the subarray of the give array using brute force approach
		for (int st = 0; st < nums.length; st++) {
			for (int j = st; j < nums.length; j++) {
				for (int k = st; k <= j; k++) {
					System.out.print(nums[k] + " ");
				}
				System.out.print(" ");
			}
			System.out.println();
		}

		int maxSum = 0;
		// now calculating max sum of subarray
		for (int st = 0; st < nums.length; st++) {
			int currSum = 0;
			for (int j = st; j < nums.length; j++) {

				currSum += nums[j];
				maxSum = Math.max(currSum, maxSum);
			}

		}
		System.out.println("max sum is " + maxSum);

		// Kadanes algorithm //Optimized way for finding maximum sum of subarray
		int currSum = 0;
		int maxxSum = 0;

		for (int i = 0; i < nums.length; i++) {
			currSum += nums[i];
			maxxSum = Math.max(maxxSum, currSum);

			if (currSum < 0) {
				currSum = 0;
			}
		}
		System.out.println("maxxsum is " + maxxSum);
	}
}
