package Array;

//Count positive, negative and zero elements.
public class CountPossitiveNegetiveZero {
	public static void main(String args[]) {
		int arr[] = {1,-1,0,2,3,0,-2,3,-4,4,5,0,0};
		int positive=0;
		int negetive = 0;
		int zero = 0;
		System.out.println("Positive Count: "+countPositive(arr,positive));
		System.out.println("negetive Count: "+countNegetive(arr,negetive));
		System.out.println("zero Count: "+countZero(arr,zero));
	}
	public static int countPositive(int arr[],int positive) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				positive++;
			}
		}
		return positive;
	}
	public static int countNegetive(int arr[],int negetive) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<0) {
				negetive++;
			}
		}
		return negetive;
	}
	public static int countZero(int arr[],int zero) {
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==0) {
				zero++;
			}
		}
		return zero;
	}
}
