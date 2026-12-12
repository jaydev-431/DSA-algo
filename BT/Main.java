package BT;
import java.util.*;

public class Main {

    // Binary Tree Node
    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Solution Class
    static class Solution {

        public List<List<Integer>> levelOrderBottom(TreeNode root) {

            List<List<Integer>> ml = new ArrayList<>();

            if (root == null) {
                return ml;
            }

            Queue<TreeNode> q = new LinkedList<>();

            q.add(root);
            q.add(null);

            List<Integer> nl = new ArrayList<>();

            while (!q.isEmpty()) {

                TreeNode curr = q.poll();

                if (curr == null) {

                    ml.add(nl);
                    nl = new ArrayList<>();

                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }

                } else {

                    nl.add(curr.val);

                    if (curr.left != null) {
                        q.add(curr.left);
                    }

                    if (curr.right != null) {
                        q.add(curr.right);
                    }
                }
            }

            Collections.reverse(ml);
            return ml;
        }
    }

    public static void main(String[] args) {

        /*
                 3
               /   \
              9     20
                   /  \
                 15    7
        */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        Solution obj = new Solution();

        List<List<Integer>> ans = obj.levelOrderBottom(root);

        System.out.println(ans);
    }
}