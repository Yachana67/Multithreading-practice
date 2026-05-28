package practice;

//second largest number is 
public class C2 {
	public static void main(String[] args) {

		int[] arr = { 4, 7, 2, 8, 8 };
		int largest = Integer.MIN_VALUE;
		int slargest = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > largest) {
				slargest = largest;
				largest = arr[i];
			}
		}
		System.out.println("second largest num is " + slargest);

	}
}
