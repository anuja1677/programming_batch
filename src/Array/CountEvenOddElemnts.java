package Array;

//Count the even and odd numbers in an array.
public class CountEvenOddElemnts {
	public static void main(String argd[]) {
		int arr[] = {1,2,3,4,5,6,7,8,9};
		int even_count = 0;
		int odd_count = 0;
		System.out.println("Even count: "+countEven(arr,even_count));
		System.out.println("odd count: "+countOdd(arr,odd_count));
	}
	public static int countEven(int arr[],int even_count) {
		for(int i =0;i<arr.length;i++) {
			if(arr[i]%2 == 0) {
				even_count++;
			}
		}
		return even_count;
	}
	public static int countOdd(int arr[],int odd_count) {
		for(int i =0;i<arr.length;i++) {
			if(arr[i]%2 != 0) {
				odd_count++;
			}
		}
		return odd_count;
	}
	
}
