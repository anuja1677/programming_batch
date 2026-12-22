package programming;

public class ConvertBinaryToDecimal {
	public static void main(String args[]) {
		int binary = 1000;
		int decimal = 0;
		int position = 1;
		
		while(binary!=0) {
			int rem = binary%10;
			decimal = decimal+rem*position;
			position = position*2;
			binary/=10;
		}
		System.out.println(decimal);
		}
}
