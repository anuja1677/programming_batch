package programming;

import java.util.Scanner;

public class PrimeNumber {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a input:");
		int input = sc.nextInt();
		int count = 0;
		for(int i = 1;i<=input;i++) 
		{
			if(input%i == 0) 
			{
				count++;
			}
		}
		if(count == 2) 
		{
			System.out.println(input+"is prime number");
		}else {
			System.out.println(input+"is not prime number");
		}
	}
}
