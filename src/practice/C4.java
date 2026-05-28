package practice;

import java.util.Arrays;

//removing duplicates from an array
public class C4 {
	public static void main(String[] args) {

//		int[] nums = { 1, 2, 2, 2, 3 };
//
//		int slow = 0;
//
//		for (int fast = 1; fast < nums.length; fast++) {
//			if (nums[slow] != nums[fast]) {
//				slow++;
//				nums[slow] = nums[fast];
//			}
//		}
//		System.out.println("arrays is " + Arrays.toString(nums));

//		int[] arr = { 2, 0, 3, 0, 4 };

//		int s = 0;
//
//		for (int f = 0; f < arr.length; f++) {
//
//			if (arr[f] != 0) {
//				
//				arr[s] = arr[f];
//				s++;
//			}
//		}
//		
//		// step 2: fill remaining with zeroes
//		for(int i = s; i < arr.length; i++) {
//		    arr[i] = 0;
//		}
//
//		System.out.println("arrays is " + Arrays.toString(arr));
//

		int[] arr2 = { -2, -5, 7, 9 };

		int slow = 0;

		for (int f = 0; f < arr2.length; f++) {

			if (arr2[f] >= 0) {
				arr2[slow] = arr2[f];
				slow++;
			}
		}
		System.out.println("arr2 is " + Arrays.toString(arr2));

		for (int i = 0; i < slow; i++) {
			System.out.print(arr2[i]);
		}

	}

}
