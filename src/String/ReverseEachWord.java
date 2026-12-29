package String;

public class ReverseEachWord {
	public static void main(String args[]) {
		String s = "welcome to qpiders";
		String word = " ";
		String rev = " ";
		String res = " ";
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch!=' ') {
				word+=ch;
			}else {
				for(int j = word.length()-1;j>=0;j--) {
					rev += word.charAt(j);
				}
				res+=" "+rev;
				rev = " ";
				word = " ";
			}
		}
		for(int i=word.length()-1;i>=0;i--) {
			rev += word.charAt(i);
		}
		res+=" "+rev;
		System.out.println(res.trim());
	}
}
