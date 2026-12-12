package BT;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeB {

  public static class Node{
		int data ;
		Node left ;
		Node right ;
		
		 public  Node(int data){
			this.data = data;
			this.left = null ;
			this.right = null ;
		}
	}
	
	public static class BinaryTree{
		static int index = -1;
		public static Node buildTree(int[] arr) {
			index++;
			if( index >= arr.length || arr[index]==-1) {
				return null;
			}
			Node newNode = new Node(arr[index]);
			newNode.left = buildTree(arr);
			newNode.right = buildTree(arr);
			return newNode ;
			
		}
		
		
		public static void PreOrder(Node root) {
			if(root==null) {
				return ;
			}
			System.out.print(root.data+" ");
			PreOrder(root.left);
			PreOrder(root.right);
			
		}
		
		public static void InOrder(Node root) {
			if(root==null) {
				return ;
			}
			InOrder(root.left);
			System.out.print(root.data+" ");
			InOrder(root.right);
		}
		
		public static void PostOrder(Node root) {
			if(root==null) {
				return ;
			}
			PostOrder(root.left);
			PostOrder(root.right);
			System.out.print(root.data+" ");
		}
		
	}
	public static void LevelOrderTraversal(Node root) {
		Queue<Node> q = new LinkedList<>();
		q.add(root);
		q.add(null);
		while(!q.isEmpty()) {
			Node currNode = q.remove();
			if(currNode==null) {
				System.out.println();
				if(q.isEmpty()) {
					break;
				}else {
					q.add(null);
				}
			}else {
				System.out.println(currNode.data+" ");
				if(currNode.left!=null) {
					q.add(currNode.left);
				}
				if(currNode.right!=null) {
					q.add(currNode.right);
				}
			}
			
		}
		
	}
//	Height of tree , why max ?
	public static int height(Node root) {
		if(root==null) {
			return 0;
		}
		int rr = height(root.left);
		int rl = height(root.right);
		
		return Math.max(rr, rl)+1;
	}
	
	public static int totalNodes(Node root) {
		if(root==null) {
			return 0;
		}
		int lc = totalNodes(root.left);
		int rc = totalNodes(root.right);
		return lc+rc+1;
	}
	
//	sum of nodes using levelOrderTraversal
	public static int SumOfNodes(Node root) {
		int sum=0; 
		Queue<Node> q = new LinkedList<>();
		q.add(root);
		q.add(null);
		while(!q.isEmpty()) {
			Node c = q.poll();
			if(c==null) {
				System.out.println();
				if(q.isEmpty()) {
					break ;
				}else {
					q.add(null);
				}
			}else {
				sum += c.data;
				if(c.left!=null) {
					q.add(c.left);
				}
				if(c.right!=null) {
					q.add(c.right);
				}
			}
		}
		return sum;
	}
	
//	sum of nodes using recursion ;
	public static int SumOfNodeValues(Node root) {
		if(root==null) {
			return 0;
		}
		int leftSum = SumOfNodeValues(root.left);
		int rightSum = SumOfNodeValues(root.right);
//		int sum =0;
		return leftSum + rightSum + root.data;
		
	}
	
//	public static void displayList(LinkedList<Integer> list) {
//		while()
//	}
	public static void flatten(Node root ,LinkedList<Integer> list) {
		if(root==null) {
			return ;
		}
		list.add(root.data);
		flatten(root.left, list);
		flatten(root.right, list);
		
		
	}
	
//	diameter = no.of nodes between longest path
//	case 1 : if diameter pases througth the root node = left height + right hight +1 
//	case 2 : if diameter doesnt pases from the root node 
	public static void  diameter(Node root) {
		
	}
	
	public static void main(String args[]) {
		int[] arr = {1,2,3,-1,-1,5,-1,-1,3,-1,6,9};
//		BinaryTreeB tree = new BinaryTreeB();
		Node root = BinaryTree.buildTree(arr);
		System.out.println("root" + root.data);
		System.out.print("PreOrder :");
		BinaryTree.PreOrder( root);
		System.out.println("");
		System.out.print("Inorder :");
		BinaryTree.InOrder(root);
		System.out.println("");
		System.out.print("PostOrder :");
		System.out.println("");
		BinaryTree.PostOrder(root);
		System.out.println("");
		System.out.println("Level Order Traversal (BFS)");
		LevelOrderTraversal(root);
		System.out.println("");
		int h = height(root);
		System.out.print("Height :"+h);
		System.out.println("");
		System.out.print("Total no.of nodes :"+totalNodes(root));
		System.out.println("");
		System.out.print("sum of values of nodes:"+SumOfNodes(root));
		System.out.println("");
		System.out.print("sumof values of nodes: "+SumOfNodeValues(root));
		
		LinkedList<Integer> list = new LinkedList<>();
		flatten(root, list);
		System.out.println("Converted into linked list");
		System.out.println(list);
	}
}
