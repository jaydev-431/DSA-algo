package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {

	   public static void backtracking(int open , int close , int n , List<String> list
			    , StringBuilder sb){
			        if(open==n && close==n ){
			            list.add(sb.toString());
			            return ;
			        }
			        // for(int i=0;i<n*2;i++){
			            if(open<n){
			            sb.append("(");
			            // open++;
			            backtracking(open+1 , close , n, list , sb);
			            sb.deleteCharAt(sb.length()-1);
			            }
			            if(close < open){
			                sb.append(")");
			                // close++;
			                backtracking(open , close+1 , n , list , sb);
			                 sb.deleteCharAt(sb.length()-1);
			            }
			        // }

			    }
			    public static List<String> generateParenthesis(int n) {
			        List<String> list = new ArrayList<>();
			          StringBuilder sb = new StringBuilder();
			        backtracking(0,0,n, list ,sb);
			        return list ;
			    }
			    public static void main(String a[]) { 
			     List<String> list = generateParenthesis(3);
			     System.out.println(list);
			     
			    }
}
