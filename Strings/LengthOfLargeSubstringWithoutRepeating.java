package Strings;

import java.util.HashMap;

public class LengthOfLargeSubstringWithoutRepeating {
	
	public static void length(String s) {
		StringBuilder sb = new StringBuilder();
		HashMap<Character,Integer> map = new HashMap<>();
		int left =0 , right =0 , max =0 ;
		while(right<s.length()) {
			char ch = s.charAt(right);
			if(map.containsKey(ch)) {
				if( sb.length() <left - right +1) {
				for(int i=left ; i<=right;i++) {
					sb.append(s.charAt(i));
				}
				System.out.println(sb.toString());
				left = Math.max(left, map.get(ch));
				}
			}
			map.put(ch, right);
			right++;
		}
	}

	public static int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        
        int left =0 , right =0 ;
        int max = 0 ;
        while(left<s.length() && right<s.length()){
           char ch = s.charAt(right);
           if(map.containsKey(ch)){
            left = Math.max(left , map.get(ch)+1);
           }
           map.put(ch,right);
           right++;
           max = Math.max(max , right-left);
        }
        return max ; 
    }
	public static void main(String args[]) {
		String s = "baaabca";
		
		System.out.println(lengthOfLongestSubstring(s));
		length(s);
	}
}
