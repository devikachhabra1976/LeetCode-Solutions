/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int levels(TreeNode root){
        if(root == null) return 0;
        int leftl = levels(root.left);
        int rightl=  levels(root.right);
        return 1+Math.max(leftl,rightl);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null) return 0;
        int own = levels(root.left)+levels(root.right);
        int b =  diameterOfBinaryTree(root.left);
        int c = diameterOfBinaryTree(root.right);
        return Math.max(own,Math.max(b,c));
    }
}