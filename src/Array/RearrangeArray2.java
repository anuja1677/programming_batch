package Array;

import java.util.Arrays;

public class RearrangeArray2 {
	public static void main(String args[]) {
		int arr[] = {1,2,3,8,4,5,8,6,7,8,9};
		int target = 8;
		for(int i=arr.length-1;i>0;i--) {
			if(arr[i]==target) {
				int temp = arr[i];
				for(int j=i;j<arr.length-1;j++) {
					arr[j] = arr[j+1];
				}
				arr[arr.length-1] = temp;
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
