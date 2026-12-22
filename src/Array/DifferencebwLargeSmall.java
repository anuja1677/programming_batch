package Array;

//Find the difference between the largest and smallest elements.
public class DifferencebwLargeSmall {

	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5,6,7,8,9};
		int large_Element=Integer.MIN_VALUE;
		int small_element = Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>large_Element) {
				large_Element = arr[i];
			}
			if(arr[i]<small_element) {
				small_element = arr[i];
			}
		}
		int differnce = large_Element - small_element;
		System.out.println("differnce between large and small:" + differnce);
	}

}
