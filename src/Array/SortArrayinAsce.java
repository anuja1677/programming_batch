package Array;

import java.util.Arrays;

public class SortArrayinAsce {

	public static void main(String[] args) {
		int arr[] = {6,7,4,8,9,0,1,2,3,5};
		//int mid = arr.length/2;
		int arr2[] = sortbyAsc(0,arr.length-1,arr);
		System.out.println(Arrays.toString(arr2));
		
	}
	public static int[] sortbyAsc(int start,int end, int arr[]) {
		//int temp[] = new int[end+1];
		//nt k=0;
		for(int i=start;i<end;i++) {
			for(int j=i+1;j<=end;j++) {
				if(arr[i]>arr[j]) {
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		return arr;
	}

}
