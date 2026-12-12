package Stack;

import java.util.Stack;

public class PushAtBottomStack2 {
public static void main(String args[]) {
	Stack<Integer> stack1 = new Stack<>();
	Stack<Integer> stack2 = new Stack<>();
	
	stack1.push(1);
	stack1.push(2);
	stack1.push(3);
	
	int data = 4;
	
	while(!stack1.isEmpty()) {
		stack2.push(stack1.pop());
		
	}
	if(stack1.isEmpty()) {
		stack1.push(data);
	}
	while(!stack2.isEmpty()) {
		stack1.push(stack2.pop());
	}
	System.out.println(stack1);
}
}
