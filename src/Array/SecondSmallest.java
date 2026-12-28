package Array;

public class SecondSmallest {
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5,5,6,7,8,9};
		int min = Integer.MAX_VALUE;
		int secondmin = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(min>arr[i]) {
				min = arr[i];
			}
		}
		System.out.println(min);
		for(int j=0;j<arr.length;j++) {
			if(secondmin>arr[j] && arr[j]!=min ) {
				secondmin = arr[j];
			}
		}
		System.out.println(secondmin);
	}
}
