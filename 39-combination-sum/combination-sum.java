class Solution {
    public void solve(int i,List<Integer> set,List<List<Integer>> ans,int[] nums,int t){
        if(i==nums.length){
            if(t==0) ans.add(new ArrayList<>(set));
            return;
        }

        if(nums[i]<=t){
            set.add(nums[i]);
            solve(i,set,ans,nums,t-nums[i]);
            set.remove(set.size()-1);
        }
        solve(i+1,set,ans,nums,t);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> set=new ArrayList<>();
        List<List<Integer>> ans=new ArrayList<>();
        solve(0,set,ans,candidates,target);
        return ans;    
    }
}