package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class DuplicateElement {
	public static void main(String args[]) {
		int arr[] = {1,2,3,6,5,6,4,7,8,9,8,4,0};
		HashMap<Integer, Integer> hm =new HashMap<Integer, Integer>();
		ArrayList<Integer>al = new ArrayList<Integer>();
		for(int i=0;i<arr.length;i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		for(int key : hm.keySet()) {
			int value = hm.get(key);
			if(value!=1) {
				al.add(key);
			}
		}
		Integer[] arr1= al.toArray(new Integer[0]);
		System.out.println(Arrays.toString(arr1));
		
	}
}
