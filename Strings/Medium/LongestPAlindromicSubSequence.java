package Strings.Medium;

import java.util.HashMap;

public class LongestPAlindromicSubSequence {

	 public static void validate(String s){
	        HashMap<Character,Integer> map = new HashMap<>();
	        for(int i=0 ;i<s.length();i++){
	            char ch = s.charAt(i);
	            if(!map.containsKey(ch)){
	                map.put(ch,1);
	            }else{
	                map.put(ch,map.get(ch)+1);
	            }
	        }
	        int c =0 ;
	        for(char n: map.keySet()){
	            if(map.get(n)%2==0){
	                    c += map.get(n) ;
	            }
	        }
	    }
	public static void main(String args[]) {
		
	}
}
