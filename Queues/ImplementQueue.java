package Queues;

import java.util.Queue;
import java.util.LinkedList;


public class ImplementQueue {
	
	public static void main(String args[]) {
		
		Queue<Integer> q = new LinkedList<>();
		
//		add element
		q.offer(1);
		q.offer(2);
		q.offer(3);
		q.offer(4);
		
		System.out.println(q.peek());
		
		q.poll();
		
		System.out.println(q.peek());
		
		System.out.println(q);
		
		System.out.println(q.size());
		
		
		
	}

}
