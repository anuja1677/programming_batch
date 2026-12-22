package programming;

import java.util.Scanner;

public class CountFactors {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a input:");
		int input = sc.nextInt();
		int count = 0;
		for(int i =1;i<=input;i++) {
			if(input%i == 0) {
				count++;
			}
		}
		System.out.println("Count :"+count);
	}
}
