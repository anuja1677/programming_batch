package programming;

import java.util.Scanner;

public class HighestPrimeNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Eneter a lowerrange");
		int lowerrange = sc.nextInt();
		System.out.println("Eneter a upperrange");
		int upperrange = sc.nextInt();
		
		for(int i=upperrange;i>=lowerrange;i--) {
			int count = 0;
			for(int j=1;j<=i;j++) {
				if(i%j == 0) {
					count++;
				}
			}
			if(count ==2) {
				System.out.println(i);
				break;
			}
		}
	}
}
