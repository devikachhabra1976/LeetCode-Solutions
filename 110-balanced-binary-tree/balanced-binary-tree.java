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
    public int solve(TreeNode root){
        if(root == null) return 0;
        int left_h = solve(root.left);
        int right_h = solve(root.right);
        if(left_h == -1 || right_h==-1) return -1;
        int diff = Math.abs(left_h-right_h);
        if(diff>1) return -1;
        return 1+Math.max(left_h,right_h);

    }
    public boolean isBalanced(TreeNode root) {
        return solve(root)==-1?false:true;
    }
}