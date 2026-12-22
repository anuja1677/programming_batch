package programming;

import java.util.Scanner;

public class Factors {
	public static void main(String args[]) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a input:");
		int input = sc.nextInt();
		for(int i=1;i<=input;i++) 
		{
			if(input%i == 0) {
				System.out.println(i);
			}
		}
	}
}
