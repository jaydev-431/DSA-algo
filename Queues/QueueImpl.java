package Queues;

public class QueueImpl {
	int[] q ;
	int front , rear =0;
	public QueueImpl(int n ) {
		q = new int[n];
	}
	public boolean isEmpty() {
		if(rear == 0) {
		return true;
		}else {
			return false;
		}
	}
	public void enQueue(int n ) {
		if(isFull()) {
			System.out.println("Queue is full");
			return ;
		}
		q[rear++] = n;
		System.out.println("added n into the q");
	}
	public int deQueue() {
		if(isEmpty()) {
			System.out.println("que is empty");
		}
		int t = q[front];
		front++;
		System.out.println(t+" is deleted");
		return t ;
	}
	public void displayQ() {
		for(int i=front ; i<= rear ; i++) {
			System.out.print(q[i]+" ");
		}
		System.out.println();
	}
	public int peek() {
		return q[front];
	}
	public boolean isFull() {
		return rear==q.length;
	}
	public static void main(String a[]) {
		QueueImpl que = new QueueImpl(5);
		que.enQueue(1);
		que.enQueue(2);
		que.enQueue(3);
		que.enQueue(4);
		System.out.println(que.peek());
		System.out.println(que.deQueue());
		System.out.println(que.peek());
		System.out.println(que.isEmpty());
		que.displayQ();
		
	}
}
