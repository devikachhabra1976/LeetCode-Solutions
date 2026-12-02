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
    public int solve(TreeNode root,long target){
        if(root == null) return 0;
        int count = 0;
        if(root.val == target){
            count++;

        }

        count+=solve(root.left,target - root.val);
          count+=solve(root.right,target - root.val);

          return count;

    }
    public int pathSum(TreeNode root, int targetSum) {
        if(root == null) return 0;

        int count = solve(root,targetSum);
        count += pathSum(root.left,targetSum);
        count += pathSum(root.right,targetSum);

        return count;

    }
}