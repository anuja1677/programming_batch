package Array;

import java.util.HashMap;

public class FindElementOccursOnce {
	public static void main(String args[]) {
		int arr[] = {1,2,3,5,1,4,3,5,4};
		HashMap<Integer, Integer>hm = new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		for(int key : hm.keySet()) {
			int value = hm.get(key);
			if(value == 1) {
				System.out.print(key);
			}
		}
	}
}
