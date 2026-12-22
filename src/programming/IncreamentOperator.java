package programming;

public class IncreamentOperator {
	public static void main(String args[]) {
		int a = 1;
		a++;
		int b = (a++)+(++a)+10+(a++);
		int c = (b++)+(++b)+20+(a++)+(++a);
		c++;
		a=0;
		System.out.println((a++ + 5)+(b++ + c++));
		System.out.println(++a);
		System.out.println(b++);
		System.out.println(c++);
	}
}
