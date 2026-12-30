package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class LeadersInarray {
	public static void main(String args[]) {
		int arr[] = {16, 17, 4, 3, 5, 2};
		int leaders = Integer.MIN_VALUE;
		int count = 0;
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]>=leaders) {
				leaders = arr[i];
				count++;
			}
		}
		int temp[] = new int [count];
		int k= count-1;
		int max = Integer.MIN_VALUE;
		for(int i=arr.length-1;i>=0;i--) {
			if(arr[i]>=max) {
				temp[k--] = arr[i];
				max = arr[i];
			}
		}
		System.out.println(Arrays.toString(temp));
	}
}
