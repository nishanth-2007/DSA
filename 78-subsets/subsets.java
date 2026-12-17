class Solution {
    public void solve(int i,int[] nums,List<Integer> set,List<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(set));
            return;
        }
        set.add(nums[i]);
        solve(i+1,nums,set,ans);
        set.remove(set.size()-1);
        solve(i+1,nums,set,ans);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> set=new ArrayList<>();
        solve(0,nums,set,ans);
        return ans;
    }
}