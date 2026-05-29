package practice;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//Find first negative number in every window of size K
public class SlidingWindowQ1 {
	public static void main(String[] args) {

		 int[] arr = {12, -1, -7, 8, -15, 30, 16, 28};
	        int k = 3;

	        Queue<Integer> q = new LinkedList<>(); // store indices
	        int n = arr.length;

	        // first window
	        for (int i = 0; i < k; i++) {
	            if (arr[i] < 0) {
	                q.add(i);
	            }
	        }

	        // process rest of array
	        for (int i = k; i < n; i++) {

	            // print answer for previous window
	            if (!q.isEmpty()) {
	                System.out.print(arr[q.peek()] + " ");
	            } else {
	                System.out.print("0 ");
	            }

	            // remove out of window elements
	            while (!q.isEmpty() && q.peek() <= i - k) {
	                q.poll();
	            }

	            // add current element if negative
	            if (arr[i] < 0) {
	                q.add(i);
	            }
	        }

	        // print last window
	        if (!q.isEmpty()) {
	            System.out.print(arr[q.peek()] + " ");
	        } else {
	            System.out.print("0 ");
	        }
		
		
	}
}
