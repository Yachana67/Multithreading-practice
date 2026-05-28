package practice;

//find largest number
public class C1 {
	public static void main(String[] args) {

		//            0  1  2  3
		int[] arr = { 4, 7, 10,2, 9};

		int largest = 0;

		for (int i = 0; i < arr.length; i++) {
			if(arr[i]>largest)
			{
				largest=arr[i];
			}

		}

		System.out.println("largets number is "+largest);
	}
}
