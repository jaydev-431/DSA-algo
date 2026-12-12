package Stack;

import java.util.ArrayList;

class StackB {

	static class Stack{
		static ArrayList<Integer> stack = new ArrayList<>();
		public static boolean isEmpty() { 
			return stack.size() ==0 ;
		}
		public static void push(int data) {
			stack.add(data);
		}
		public static void pop() {
			if(isEmpty()) {
				System.out.println(-1);
			}
			int d = stack.get(stack.size()-1);
			stack.remove(stack.size()-1);
			System.out.println("removed :"+d);
		}
		public static void peek() {
			System.out.println(stack.get(stack.size()-1));
		}
	}
	public static void main(String args[]) {
//		Stack s = new Stack();
		Stack.push(1);
			Stack.push(2);
		Stack.push(3);
		Stack.peek();
		Stack.pop();
		Stack.peek();
	}
}
