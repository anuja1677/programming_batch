package Pattern;

public class NumberPattern2 {
	public static void main(String args[]) {
		int num = 3;
		for(int i = 1;i<num;i++) {
			int m=i;
			int n=1;
			for(int j = 1;j<num;j++) {
				if((i+j>num) && (j-i <num)) {
					if(j<=num) {
						System.out.print(m-- + " ");
					}else {
						System.out.print(n++ + " ");
					}
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
