package Stack;

import java.util.Stack;

public class DuplicateParentheses {
	
	public static boolean isDuplicate(String s ) {
		Stack<Character> stack = new Stack<Character>();
		for(int i=0 ;i<s.length();i++) {
			int count =0 ;
			char ch = s.charAt(i);
			if(ch==')') {
//				this loop pops elements untill it reaches the opening pair , it doesnt pop the opening pair . 
				while(stack.peek()!='(') {
					stack.pop();
					count++;
				}
				if(count < 1) {
					return true ;
				}else {
					stack.pop();
//					removing the opening pair of the closing one .
				}
			}else {
				stack.push(ch);
			}
		}
		
		return false;
	}

	public static void main(String args[]) {
		String s = "((a+c)+(a+b))";
		String s2 = "((a+b))";
		System.out.println(isDuplicate(s));
		System.out.println(isDuplicate(s2));
		
	}
}
