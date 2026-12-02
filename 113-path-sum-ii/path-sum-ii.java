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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        dfs(ans,path,targetSum,root);
        return ans;

    }

    public void dfs(List<List<Integer>> ans,List<Integer> path,int targetSum,TreeNode root){
        if(root == null) return;
        
        path.add(root.val);
        targetSum -= root.val;
        if(root.left == null && root.right==null){
            if(targetSum == 0){
                ans.add(new ArrayList<>(path));
            }
        }

        dfs(ans,path,targetSum,root.left);
        dfs(ans,path,targetSum,root.right);
        path.remove(path.size()-1);
    }
}