package programming;

public class Increament2 {
	public static void main(String args[]) 
	{
		int a = 1;
		int b = (a++) + (++a) + (a--) +(--a);
		b = 0;
		System.out.println((b++ + ++a)+(a-- + ++b));
		int c = (b++) + (++b) + (b++) + (++a) + (--b);
		int x = (a++) +(b++) + (c++) + (--a) + (--b) + (--c);
		System.out.println(a++);
		System.out.println(b--);
		System.out.println(c+x);
		System.out.println(x-- + ++x);	
	}
}
