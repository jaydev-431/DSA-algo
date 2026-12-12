package Stack;

import java.util.Stack;

public class ReverseStack2 {

	public static void main(String args[]) {
		Stack<Integer> stack = new Stack<Integer>();
		Stack<Integer> revStack = new Stack<Integer>();
		
		stack.push(10);
		stack.push(20);
		stack.push(30);
		
		while(!stack.isEmpty()) {
			revStack.push(stack.pop());
		}
		System.out.println(revStack);
	}
}
