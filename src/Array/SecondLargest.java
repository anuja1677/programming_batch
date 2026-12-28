package Array;

public class SecondLargest {
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5,6,7,8,9,0};
		int max = Integer.MIN_VALUE;
		int secondmax = Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println(max);
		for(int j=0;j<arr.length;j++) {
			if(secondmax<arr[j] && arr[j]!=max) {
				secondmax = arr[j];
			}
		}
		System.out.println(secondmax);
	}
}
