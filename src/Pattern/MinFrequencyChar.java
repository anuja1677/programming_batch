package Pattern;

public class MinFrequencyChar {
	public static void main(String args[]) {
		String s = "asaaaadf";
		int mincount = Integer.MAX_VALUE;
		String minchar=" ";
		String Dupli = duplicate(s);
		for(int i=0;i<Dupli.length();i++) {
			char ch = Dupli.charAt(i);
			int count = 0;
			for(int j=0;j<s.length();j++) {
				char ch1 = s.charAt(j);
				if(ch == ch1) {
					count++;
				}
			}
			if(count == 1) {
				minchar += ch; 
			}
			if(count < mincount) {
				mincount = count;
				minchar+=ch;	
			}
		}
		System.out.println(minchar);
	}
	public static String duplicate(String s) {
		String res = "";
		if(s.length() == 1) {
			return s;
		}
		for(int i=0;i<s.length();i++) {
			char ch1 = s.charAt(i);
			int count = 0;
			for(int j=i+1;j<s.length();j++) {
				char ch2 = s.charAt(j);
				if(ch1 ==ch2) {
					count++;
				}
			}
			if(count == 0) {
				res+=ch1;
			}
		}
		return res;
	}
}
