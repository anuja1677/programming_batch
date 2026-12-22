package Pattern;

public class NumberPattern {
	public static void main(String args[]) {
		int num = 3;
		int m = 1;
		int n = 1;
		for(int i = 1;i<num;i++) {
			for(int j=1;j<num*2;j++) {
				if(i+j>num && j-i<num) {
					if(j<=num) {
						System.out.print(m++ + " ");
					}else {
						m = i-1;
						System.out.print(m-- + " ");
					}
				}else {
					System.out.println(" ");
				}
				
			}
			System.out.println();
		}
	}
}
