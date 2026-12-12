package Stack;

import java.util.LinkedList;
import java.util.Queue;

class MyStack {
	
	Queue<Integer> q1 = new LinkedList<>();
	Queue<Integer> q2 = new LinkedList<>();
			

    public MyStack() {
        
    }
    
    public void push(int x) {
        while(!q1.isEmpty()) {
        	q2.offer(q1.peek());
        	q1.remove();
        	
        }
        q1.offer(x);
        while(!q2.isEmpty()) {
        	q1.offer(q2.peek());
        	q2.remove();
        }
        
        
    }
    
    public int pop() {
    	int ans = q1.peek();
    	q1.remove();
    	return ans;
        
    }
    
    public int top() {
        return q1.peek();
    }
    
    public boolean empty() {
        return q1.isEmpty();
    }
}



public class StackUsingQueues {

	public static void main(String args[]) {
		MyStack m = new MyStack();
		
	}
}
