package Array;

public class TowArraysEqual {
	public static void main(String args[]) {
		int arr1[] = {1,2,3,4,5,7,8};
		int arr2[] = {1,2,3,4,5,7,8};
		boolean ischeck = true;
		for(int i=0;i<arr1.length;i++) {
			for(int j=0;j<arr2.length;j++) {
				if(arr1[i] != arr2[j]) {
					ischeck = false;
				}
			}
		}
		if(ischeck == true) {
			System.out.println("this two array is same");
		}else {
			System.out.println("this two arrays are not same");
		}
	}
}
