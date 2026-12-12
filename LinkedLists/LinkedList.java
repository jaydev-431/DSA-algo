package LinkedLists;
//import java.util.LinkedList;
public class LinkedList {

	public static  class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	Node head = null;
	Node tail = null;

	public static void main(String args[]) {
			int[] arr = {1,2,3,4,5,6,7  };
			LinkedList ll = new LinkedList();
			for(int i=0 ;i<arr.length;i++) {
//				ll.addNodeAtEnd(arr[i]);
				ll.AddNodeAtBeginning(arr[i]);
	}
			ll.displayList();
			Node rhead = new Node(1);
			rhead.next =  new Node(2);
			rhead.next.next = new Node(3);
			rhead.next.next.next = rhead ;
			ll.hasCycle(rhead);
	}
	
	public void AddNodeAtBeginning(int data ) {
		Node newNode = new Node(data);
		if(head!=null) {
			newNode.next = head;
			head = newNode;
		}else {
			System.out.println("No head ");
		}
	}
	
	public void addNodeAtEnd(int data) {
		LinkedList ll = new LinkedList();
		Node newNode = new Node(data);
		if(head==null && tail==null) {
			head = newNode;
			tail = newNode;
		}else {
			tail.next = newNode;
			tail = newNode ;
		}
	}
	public void deleteAtEnd() {
		if(head!=null) {
		Node temp = head ; 
		while(temp.next.next!=null) {
			temp = temp.next;
		}
		temp.next = null;
		}else {
			System.out.println("LL is empty to delete ");
		}
	}
	public void deleteAtBegining() {
		if(head!=null) {
//			Node temp = head ;
			head = head.next ;
		}else {
			System.out.println("No ll to delete ");
		}
	}

	public void addAtMiddle(int data,int index) {
		if(head!=null) {
			Node newNode = new Node(data);
			Node temp = head ;
			int count=0;
			while(temp!=null) {
				if(count == index) {
					newNode.next = temp.next;
					temp.next = newNode;
					break;
				}
				count++;
				temp=temp.next;
			}
			
		}
	}
	public int Size() {
		Node temp = head;
		int count =0;
		while(temp!=null) {
			temp=temp.next;
			count++;
		}
		return count;
	}
	
	public void removeNthNodeFromEnd(int n) {
		int size = Size();
		if(size <n || size==0) {
			System.out.println("noo");
			return ;
		}
		if(size==n) {
			
		}
		int start = size - n+1;
		Node temp = head ;
		for(int i=0;i<start-1;i++) {
			temp=temp.next;
		}
		temp.next = temp.next.next ;
		
	}
	
	
	
	public void removeElements(int data) {
		while(head!=null && head.data == data) {
			head = head.next ;
		}
		Node temp = head ;
		while(temp!=null && temp.next!=null) {
			if(temp.next.data==data) {
				temp.next=temp.next.next;
			}else {
				temp = temp.next;
			}
		}
	}
	
	public void displayList() {
		Node temp= head ;
		
		while(temp!=null) { 
			System.out.print(temp.data +" ");
			temp = temp.next ;
		}
		System.out.println();
	}
	public static void hasCycle(Node head) {
		Node slow = head ;
		Node fast = head ;
		while(fast!=null &&  fast.next!=null) {
			slow = slow.next ;
			fast = fast.next.next ;
			if(slow==fast) {
				System.out.println("Loop exists");
				return ;
			}
		}
		System.out.println("No loop");
	}
	
	
//	public void linkedListUsingInterface() {
//		LinkedList<Integer> ll= new LinkedList<Integer>();
//		
//	}
	
	public static void removeCycle(Node head) {
		Node slow = head ;
		Node fast = head ;
		boolean flag ;
		while(fast!=null &&  fast.next!=null) {
			slow = slow.next ;
			fast = fast.next.next ;
			if(slow==fast) {
				flag = true ;
				break ;
			}
			}
		
		
		// finding first meet point
		slow=  head ;
		Node prev = null ;
		  if(slow==fast){
//              return slow ;
//			  checking imeediatly after slow = head ;
          }
		while(slow!=fast) {
		prev = fast ;
		slow=slow.next;
		fast = fast.next;
		}
		prev.next = null ;
		
	}
	
	public static Node getMid(Node head) {
		Node slow = head ,fast = head.next;
//		initializing fast = head.next to get last node of the first half .
//		if fast = head , we get first node of the second half
		while(fast!=null && fast.next!=null) {
			fast = fast.next.next ;
			slow = slow.next ;
		}
		return slow ; // last node of the first half
	}
	
	 public static Node merge(Node head1 , Node head2){
	        Node dummy = new Node(-1);
	        Node temp = dummy ;
	        while(head1!=null && head2!=null){
	            if(head1.data < head2.data){
	                temp.next = head1 ;
	                head1 = head1.next ;
	            }else{
	                temp.next = head2 ;
	                head2 = head2.next ;
	            }
	            temp = temp.next ;
	        }
	        while(head1 != null){
	            temp.next = head1;
	            temp = temp.next ;
	            head1 = head1.next ;
	        }
	        while(head2!=null){
	            temp.next = head2 ;
	            temp = temp.next ;
	            head2 = head2.next ;
	        }
	        return dummy.next ;
	    }
	    public Node sortList(Node head) {
	        if(head==null || head.next==null){
	            return head ;
	        }
	        Node mid = getMid(head);
	        Node rightHead = mid.next ;
	        mid.next = null ;
	        Node left = sortList(head);
	        Node right = sortList(rightHead);
	        return merge(left , right);
	    }
	
	public void isPalindrome(Node head) {
		
	}
	
	public void MergeSort() {
		
		
	}
	
	
	
	public void random(Node head) {
		
	}
	
	
	
	
	
	
}
