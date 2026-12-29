package Array;

import java.util.ArrayList;
import java.util.Arrays;

public class MergeTwoArrays {
	public static void main(String args[]) {
		int arr1[] = {1,2,3,4,5,6};
		int arr2[] = {1,2,7,8,9,0};
		ArrayList<Integer>al = new ArrayList<Integer>();
		for(int i=0;i<arr1.length;i++) {
			al.add(arr1[i]);
		}
		for(int i=0;i<arr2.length;i++) {
			if(!al.contains(arr2[i])) {
				al.add(arr2[i]);
			}
		}
		Object temp[] = al.toArray();
		System.out.print(Arrays.toString(temp));
	}
}
