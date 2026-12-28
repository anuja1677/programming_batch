package Array;

import java.util.HashMap;

public class FrequencyElementInArrray {
	public static void main(String args[]) {
		int arr[] = {1,2,3,8,4,5,8,6,7,8,9};
		HashMap<Integer, Integer>hm = new HashMap<Integer,Integer>();
		for(int i=0;i<arr.length;i++) {
			hm.put(arr[i], hm.getOrDefault(arr[i], 0)+1);
		}
		for(int key : hm.keySet()) {
			int value = hm.get(key);
			if(value !=0) {
				System.out.println(key+" :"+ value);
			}
		}
	}
}
