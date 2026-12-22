package Array;

//Print array elements in reverse order.
public class PrintReverseArray {
	public static void main(String args[]) {
		int arr[] = {1,3,4,5,6,7,8,9,0};
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
