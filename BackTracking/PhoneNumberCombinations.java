package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class PhoneNumberCombinations {
	public static void backtrack(String[] map , StringBuilder sb , List<String> list , String digits , int index  ){
        if(index==digits.length()){
            list.add(sb.toString());
            return ;
        }
        String s =  map[digits.charAt(index)-'0'];
        for(char c : s.toCharArray()){
            sb.append(c);
            backtrack(map,sb,list,digits,index+1);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        
       String map[] = {
        "",
        "",
        "abc",
        "def",
        "ghi",
        "jkl",
        "mno",
        "pqrs",
        "tuv",
        "wxyz"
       };
        backtrack(map,sb,list,digits,0);
        return list;
    }
}
