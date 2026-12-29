package Array;

import java.util.Arrays;

public class FindCommonElemnets {
	public static void main(String args[]) {
		int arr1[] = {1,2,3,4,5,6,7};
		int arr2[] = {5,6,7,8,9,0};
		int count = 0;
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i] == arr2[j]) {
					count++;
				}
			}
		}
		int temp[] = new int[count];
		int k=0;
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i] == arr2[j]) {
					temp[k++] = arr1[i];
				}
			}
		}
		System.out.println(Arrays.toString(temp));
	}
}
