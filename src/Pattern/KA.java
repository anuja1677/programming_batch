package Pattern;

public class KA {
	public static void main(String args[]) {
		int num = 3;
		for(int i=1;i<num*2;i++) {
			for(int j=1;j<=num*2;j++) {
				if((j==1)||(i+j == num+1)||(i-j==num-1)||(j==num+1 && i!=1)||(j-i==num+1)||(j==num*2 && i!=1)||(i==num && j==2*num-1)) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
