class Solution {
    public void helper(int[] arr,int idx,int target,List<Integer> curr,List<List<Integer>> ans){
        if(target==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(target<0 || idx==arr.length){
            return;
        }

        curr.add(arr[idx]);
        helper(arr,idx,target-arr[idx],curr,ans);
        curr.remove(curr.size()-1);
        helper(arr,idx+1,target,curr,ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(candidates,0,target,new ArrayList<>(),ans);
        return ans;
    }
}