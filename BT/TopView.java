package BT;
class TopView{
   static class Node{
        int data ;
        Node left; 
        Node right ;
        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null ;
        }
    }

    // Node root = 
    static int index  ;
    public static Node buildTree(int[] arr){
        index =-1 ;
        return insert(arr);
    }
    public static  Node insert(int[] arr ){
        index++;
        if(index>=arr.length || arr[index]==-1){
            return null;
        }
        Node n = new Node(arr[index]);
        n.left = insert(arr);
        n.right = insert(arr);
        return n ;
    }

    public static void display(Node root){
        if(root==null){
            return ;
        }
        System.out.print(root.data+" ");
        display(root.left);
        display(root.right);
    }

    public static void InOrder(Node root){
        if(root==null){
            return ;
        }
        InOrder(root.left);
        System.out.print(root.data+" ");
        InOrder(root.right);
    }
    public static void main(String args[]){
        int arr[]  = {1,2,4,-1,-1,4,-1,-1,6,-1,-1};
        TopView v  = new TopView();
        Node root = v.buildTree(arr);
        System.out.println("Tree Built");
        display(root);
    }
}