package Array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class RemoveDuplicateElement {
	public static void main(String aegs[]) {
		int arr[] = {1,2,3,4,3,4,5,6,7,6,8,9};
		HashMap<Integer, Integer>hm = new HashMap<Integer, Integer>();
		ArrayList<Integer>ar = new ArrayList<Integer>();
		for(int i=0;i<arr.length;i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		for(int key : hm.keySet()) {
			int value = hm.get(key);
			if(value == 1) {
				ar.add(key);
			}
		}
		Object[] arr2 = ar.toArray();
		System.out.println(Arrays.toString(arr2));
	}
}
