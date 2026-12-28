package Array;

import java.util.Arrays;

public class SortArrayinDesc {
	public static void main(String args[]) {
		int arr[] = {1,4,5,3,6,2,9,0,8,7};
		int arr1[] = sortByDesc(0,arr.length-1,arr);
		System.out.println(Arrays.toString(arr1));
		
	}
	public static int[] sortByDesc(int start,int end,int arr[]) {
		for(int i=start;i<end;i++) {
			for(int j=i+1;j<=end;j++) {
				if(arr[i]<arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr;
	}
}
