package Strings;

public class LongestPalindromicSubstring {
	
	
	
	
public static void main (String args[]) {
	
	String s= "aninaonweopoewnoawjf";
	String sp ="";
	
	for(int i=1;i<s.length();i++) {
		int low = i;
		int high= i;
		while((low>=0 && high<s.length()) && s.charAt(low)==s.charAt(high)) {
			
			low--;
			high++;
		}
		String palindrome = s.substring(low+1, high);
		if(sp.length()<palindrome.length()) {
			sp = palindrome;
		}
	
	 low = i;
	 high = i+1;
	 while((low>=0 && high < s.length())&& s.charAt(low)==s.charAt(high)) {
		
		 high++;
		 low--;
	 }
	 palindrome = s.substring(low+1, high);
	 if(sp.length()<palindrome.length()) {
		 sp=palindrome;
	 }
	}
	System.out.println(sp);
}
}
