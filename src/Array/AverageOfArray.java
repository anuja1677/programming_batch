package Array;

//Find the average of array elements
public class AverageOfArray {
	public static void main(String args[]) {
		int arr[] = {1,2,2,34,5,6,7,8};
		int sum = 0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		int avg = sum/2;
		System.out.println(avg);
	}
}
