package Array;

import java.util.HashMap;

public class FindMaximumDiffbtwTwoElements {
	public static void main(String args[]) {
		int arr[] = {1,2,5,6,3,7,4,9,8,0};
		int max = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				int diff = arr[i]-arr[j];
				if(max<diff) {
					max = diff;
				}
			}
		}
		System.out.println(max);
	}
}
