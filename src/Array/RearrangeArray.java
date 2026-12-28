package Array;

import java.util.Arrays;
//here target elements are arrange in front.
public class RearrangeArray {
	public static void main(String args[]) {
		int arr[] = {1,2,8,6,4,8,6,8};
		int target = 8;
		for(int i =0;i<arr.length;i++) {
			if(arr[i]==target) {
				int temp = arr[i];
				for(int j=i;j>0;j--) {
					arr[j] = arr[j-1];
				}
				arr[0] = temp;
			}
			
			
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}
}
