package programming;

import java.util.Scanner;

public class PrimeNumberofGivenRange {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a lowerange");
		int lowerrange = sc.nextInt();
		System.out.println("enter a higherrange");
		int higherrange = sc.nextInt();
		
		for(int i = lowerrange;i<=higherrange;i++) {
			int count=0;
			for(int j=1;j<=i;j++) {
				if(i%j==0) {
					count++;
				}
			}
			if(count == 2)System.out.println(i);
		}
		
	}
}
