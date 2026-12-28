package String;

public class PalindromWord {
	public static void main(String args[]) {
		String s = "I Love My Mom and Dad";
		String word ="";
		String res="";
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(ch == ' ') {
				if(isPalindrom(word)) {
					res+=word+" ";
				}
				word ="";
			}else {	
				word+=ch;
			}
			//word = " ";
		}
		if(isPalindrom(word)) {
			res+=word;
		}
		System.out.println(res);
	}
	public static boolean isPalindrom( String word) {
		String s = word.toLowerCase();
		int i=0;
		int j= s.length()-1;
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				return false;
			}
			i++;
			j--;
		}
		return true;
	}
}
