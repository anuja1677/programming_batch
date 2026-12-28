package Array;

import java.util.HashMap;

public class MoreFrequencyElement {
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5,8,6,8,6,9,8};
		HashMap<Integer, Integer>hm = new HashMap<Integer, Integer>();
		for(int i=0;i<arr.length;i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		int max = 1;
		for(int key : hm.keySet()) {
			int value = hm.get(key);
			if(value>max) {
				max = value;
			}
		}
		for(int key:hm.keySet()) {
			int value = hm.get(key);
			if(value ==max) {
				System.out.print(key);
			}
		}
	}
}
