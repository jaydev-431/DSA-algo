package Queues;

public class QueUsingLL {
	
	class Node{
		int data ;
		Node next ;
		Node(int data){
			this.data = data ;
			this.next = null;
		}
	}
	Node front = null;
	Node rear = null ;
	public void EnQueue(int data) {
		Node n = new Node(data);
		if(front ==null && rear ==null) {
			front = n ;
			rear = n ;
		}else {
		rear.next = n ;
		rear = n ;
		}
		System.out.println(rear.data);
	}
	public void deQue() {
		if(front ==null && rear ==null) {
			System.out.println("Que is empty");
		}
		int r = front.data;
		front = front.next ;
		System.out.println(r+" is removed");
	}
	
	public static void main(String args[]) {
		
	}
}
