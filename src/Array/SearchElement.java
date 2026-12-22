package Array;

//Search for an element in an array
public class SearchElement {
	public static void main(String args[]) {
		int arr[] = {1,2,3,4,5,6,7,8,89,0};
		int serachElement = 89;
		for(int i=0;i<arr.length;i++) {
			if(arr[i] == serachElement) {
				System.out.println(i);
				break;
			}
		}
	}
}
