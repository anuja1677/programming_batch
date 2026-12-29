package Array;

import java.util.Arrays;

public class MoveAllZeroEnd {
	public static void main(String args[]) {
		int arr[] = {1,0,3,4,0,5,6,0,9};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==0) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		System.out.print(Arrays.toString(arr));
	}
}
