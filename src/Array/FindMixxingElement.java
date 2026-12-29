package Array;

public class FindMixxingElement {
	public static void main(String args[]) {
		int arr[] = {2,3,4,5,6};
		for(int i=1;i<arr.length+1;i++) {
			boolean ismising = false;
			for(int j=0;j<arr.length;j++) {
				if(i==arr[j]) {
					ismising = true;
					break;
				}
			}
			if(!ismising) {
				System.out.println(i);
			}
			
		}
	}
}
