package Stack;

import java.util.Stack;

public class ReverseString {
public static void main(String args[]) {
	Stack<Character> stack = new Stack<>();
	String s = "abcdefG";
	
	for(int i=0;i<s.length();i++) {
		stack.push(s.charAt(i));
	}
	StringBuilder sb = new StringBuilder();
//	as String is immutable , we are using Stringbuilder as a resultant object .
	while(!stack.isEmpty()) {
		sb.append(stack.pop());
	}
	
	System.out.println(sb.toString());
	
	
}
}
