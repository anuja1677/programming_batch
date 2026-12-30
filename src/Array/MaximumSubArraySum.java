package Array;

public class MaximumSubArraySum {
	public static void main(String args[]) {
		int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int max = Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++) {
			int sum = arr[i];
			for(int j=i+1;j<arr.length;j++) {
				sum += arr[j];
				if(max < sum) {
					max = sum;
				}
			}
		}
		System.out.println("Maximum SubArray Sum :" + max);
	}
}
