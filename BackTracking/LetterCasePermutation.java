package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class LetterCasePermutation {
	public static void Permutation(List<String> result , StringBuilder sb , String s ,int i){
        if(sb.length()== s.length()){
            result.add(sb.toString());
            return ;
        }
        char ch = s.charAt(i);
        if(Character.isLetter(ch)){
            sb.append(Character.toLowerCase(ch));
            Permutation(result,sb,s,i+1);
            sb.deleteCharAt(sb.length()-1);

            sb.append(Character.toUpperCase(ch));
            Permutation(result,sb,s,i+1);
            sb.deleteCharAt(sb.length()-1);
        }else{
            sb.append(ch);
       Permutation(result,sb ,s,i+1);
       sb.deleteCharAt(sb.length()-1);

        }
        
    }
    public static void letterCasePermutation(String s) {
        StringBuilder sb = new StringBuilder();
        List<String> result = new ArrayList<>();
        Permutation(result,sb,s,0);
        System.out.println(result);
//        return result;
    }
    public static void main(String a[]) {
    	String s = "AbC1234DeV";
    	letterCasePermutation(s);
    }
}
