package programming;

import java.util.Scanner;

public class SmallestPrimeNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a lowerrange");
		int lowerrange = sc.nextInt();
		System.out.println("Enter a upperrange");
		int upperrange = sc.nextInt();
		
		for(int i = lowerrange;i<=upperrange;i++) {
			int count = 0;
			for(int j=1;j<=i;j++) {
				if(i%j == 0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println("smallest number:"+i);
				break;
			}
		}
	}
}
