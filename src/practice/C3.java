package practice;

import java.util.Arrays;

//reverse an array
public class C3 {
	public static void main(String[] args) {

		int[] arr = { 4, 2, 6, 8 };

		int[] revArr = new int[arr.length];
		int j = 0;
		for (int i = arr.length - 1; i >= 0; i--) {
			revArr[j] = arr[i];
			j++;
		}
		System.out.println(Arrays.toString(revArr));
	}
}
