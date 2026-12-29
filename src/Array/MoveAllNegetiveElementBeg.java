package Array;

import java.util.Arrays;

public class MoveAllNegetiveElementBeg {
	public static void main(String args[]) {
		int arr[] = {1,2,3,-1,4,5,-2,0,-3,6,7,9};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i]<0) {
					int temp =arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}
}
