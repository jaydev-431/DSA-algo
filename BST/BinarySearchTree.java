package BST;

import java.util.ArrayList;

public class BinarySearchTree {
//	In BST , duplicates cannot be maintained.
//	Inorder(left->Root->right) Traversal of a BST gives a Sorted order of data of all nodes .
//  BST makes search efficient .
//	TC for searching a node is O(n) , In worst case for skewd tree is O(n).
	static class Node{
		int data ;
		Node left ;
		Node right ;
		public Node(int data ) {
			this.data=data;
			this.left=null;
			this.right=null;
		}
	}
	public static Node buildTree(Node root , int val) {
		if(root==null) {
			return  new Node(val);
//			return root;
		}
		if(root.data > val) {
			root.left = buildTree(root.left,val);
//		}else if(root.data < val) {
		}else {
			root.right=buildTree(root.right, val);
		}
		return root;
	}
	
	public static boolean searchInBst(Node root , int data) {
		if(root==null) {
			return false;
		}
		if(root.data==data) {
			return true;
		}
		boolean is= false;
		if(root.data > data) {
			 is = searchInBst(root.left, data);
		}else {
			 is = searchInBst(root.right, data);
		}
		return is ;
	}
	
//		 3 Cases ,
//		1) No child (leaf node)
//		2) one child
//		3) two  child
//		Inorder successor in BST is left most node in right subtree .
	public static Node deleteNode(Node root , int val) {
		if(root.data < val ) {
			root.right = deleteNode(root.right, val);
		}else if(root.data > val ) {
			root.left = deleteNode(root.left, val);
		}else {
//			 case 1 : leaf node
			if(root.left==null && root.right==null) {
				return null ;
			}else if(root.left==null) {
				return root.right ;
			}else if(root.right==null) {
				return root.left ;
			}
//			case : both the children 
			Node iS = findInorderSuccessor(root.right);
			int iSData = iS.data ;
			root.data = iSData ;
			root.right = deleteNode(root.right, iSData);
		}
		
			return root ;
		
	}
	public Node insertIntoBST(Node root, int val) {
        if(root==null){
            return new Node(val);
        }
        if(root.data > val){
            root.left = insertIntoBST(root.left,val);
        }else{
            root.right = insertIntoBST(root.right , val);
        }
        return root;
    }
	public static Node findInorderSuccessor(Node root) {
		while(root.left != null) {
			root = root.left ;
		}
		return root;
	}
	
	public static void Inorder(Node root) {
		if(root==null) {
			
			return ;
		}
		Inorder(root.left);
		System.out.print(root.data+" ");
		Inorder(root.right);
//		System.out.println("Inorder Traversal ^");
	}
	
	public static void PreOrder(Node root) {
		if(root==null) {
			return ;
		}
		System.out.print(root.data+" ");
		PreOrder(root.left);
		PreOrder(root.right);
//		root -> left -> right 
	}
	
	public static void PostOrder(Node root) {
		if(root==null) {
			return ;
		}
		PostOrder(root.left);
		PostOrder(root.right);
		System.out.print(root.data+" ");
	
	}
	
	public static void printInRange(Node root , int start , int end ) {
			if(root == null) {
				return ;
			}
			
			if(root.data >= start && root.data<=end) {
				System.out.print(root.data+" ");
			}
			if(root.data > start) {
				printInRange(root.left, start, end);
			}
			if(root.data < end) {
				printInRange(root.right, start, end);
			}
		
	}
	public static int height(Node root) {
		   if(root==null){
	            return 0;
	        }
	        int left = height(root.left);
	        int right = height(root.right);
	        int h =  Math.max(left, right) + 1 ;
//	        System.out.println(h);
	        return h  ;
	}
//	public static void displayTree(Node root) {
//		if(root==null) {
//			System.out.println("Tree is empty");
//			
//		}
//		
//	}
	
	public static void printPath(ArrayList<Integer> path) {
		for(int i=0 ;i<path.size();i++) {
			System.out.print(path.get(i)+"->");
		}
		System.out.println("null");
	}
//	Root to leaf paths 
	public static void rootToLeafPath(Node root , ArrayList<Integer> path) {
		if(root==null) {
			return ;
		}
		path.add(root.data);
		if(root.left == null && root.right==null) {
			printPath(path);
		}
		rootToLeafPath(root.left, path);
		rootToLeafPath(root.right, path);
		path.remove(path.size()-1);
	}
	
//	checking whether the BST is in correct order or not .
//	first check : Apply InOrder traversal to the BST , 
//	if the result is in th  e sorted order then it is a valid BST.
//	Another method to check valid BST is ,
//	check MAX value from left subtree is < root.data , and
//	check MIN value from right subtree id > root.data .
	public static boolean validBST(Node root , Node min , Node max) {
		if(root==null) {
			return true;
		}
		if(min != null && root.data <= min.data ) {
			return false;
		}
		if(max!=null && root.data >= max.data) {
			return false ;
		}
		return validBST(root.left , min, root)&& validBST(root.right, root, max) ;
		
	}
	
	public static boolean validBST(Node root) {
		 if(root==null) {
			 return true ;
		 }
		 int max = findMax(root.left);
		 int min = findMin(root.right);
		 if(root.data > max && root.data < min) {
			 return true ;
		 }else {
			 return false ;
		 }
	}
	
	public static int findMax(Node root) {
		if(root.right == null) {
			return root.data ;
		}
		return findMax(root.right);
	}
	
	
	public static int findMin(Node root) {
		if(root.left == null) {
			return root.data;
		}
		return findMax(root.left);
	}
	
	public static Node mirrorBst(Node root) {
		if(root == null) {
			return null;
		}
		Node left = mirrorBst(root.left);
		Node right = mirrorBst(root.right);
		root.left = right ;
		root.right = left ;
		return root ;
	}
	
	public static void isBalanced(Node root) {
		int left = height(root.left);
		int right = height(root.right);
		if(Math.abs(right-left)<=1) {
			System.out.println("BST is Balanced");
		}else {
			System.out.println("Not balanced");
		}
	}
	public static Node BalancedBST(int[] arr , int start , int end) {
		if(start > end) {
			return null ;
		}
		int mid = (start+end)/2 ;
		Node root = new Node(arr[mid]);
		root.left = BalancedBST(arr, start, mid-1);
		root.right = BalancedBST(arr, mid+1, end);
		
		return root ;
	}
	public static void main(String a[]) {
		int[] values = {5,1,3,4,2,7,8,6,9};
		Node root = null;
		for(int i=0;i<values.length;i++) {
			 root = buildTree(root, values[i]);
		}
		System.out.print("Inorder Traversal : ");
		Inorder(root);
		System.out.println();
		System.out.print("Preorder Traversal : ");
		PreOrder(root);
		System.out.println();
		System.out.print("PostOrder Traversal : ");
		PostOrder(root);
		System.out.println();
		printInRange(root, 5, 9);
		System.out.println();
		System.out.println("Height of the tree");
		System.out.println(height(root));
		System.out.println();
		System.out.println("After deletion");
		deleteNode(root, 7);
		PreOrder(root);
		System.out.println();
		System.out.println("All paths from root to leaf");
		rootToLeafPath(root, new ArrayList<>());
		System.out.println();
		if(validBST(root, null,  null)) {
			System.out.println("BST is balanced");
		}else {
			System.out.println("BST is not balanced");
		}
//		valid BST my approach 
		if(validBST(root)) {
			System.out.println("BST is balanced");
		}else {
			System.out.println("BST is unequal");
		}
		System.out.println("Mirroring a BST");
		System.out.println("Before mirroring");
		PreOrder(root);
		System.out.println();
		System.out.println("After mirroring: ");
		PreOrder(mirrorBst(root));
		System.out.println();
		System.out.println("Balanced BSt :");
		BalancedBST(values, 0, values.length-1);
		isBalanced(root);
		
	}
}
