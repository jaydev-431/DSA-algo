package Stack;

import java.util.Stack;

public class StackImpl {
	public static void main(String args[]) {
		Stack<Integer> stack = new Stack<>(); 
		
		stack.push(10);
		stack.push(20);
		stack.push(30);
		
		System.out.println(stack.pop());
		System.out.println(stack.peek());
		System.out.println(stack.isEmpty());
		System.out.println(stack.size());
		stack.push(50);
		stack.push(60);
		stack.push(70);
		stack.reversed();
		System.out.println(stack);
	}
}
