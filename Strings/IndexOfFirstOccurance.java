package Strings;

public class IndexOfFirstOccurance {
	
	public static int IndexLogic(String s , String h) {
		for(int i=0;i<=s.length()-h.length();i++) {
			int j=0;
			while(j<h.length() && (s.charAt(i+j)==h.charAt(j))) {
				j++;
			}
			if(j==h.length()) {
				return i;
			}
		}
		return -1;
	}

	public static int index(String s , String h) {
		return s.indexOf(h);
	}
	public static void main(String args[]) {
		String s = "sayhellotoJD";
		String h = "JD";
		System.out.println("Index of first occurance using inbuilt String method :"+index(s, h));
		System.out.println("Index of first occurance using logic :"+IndexLogic(s, h));
	}
}
