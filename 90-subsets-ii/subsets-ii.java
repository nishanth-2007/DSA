class Solution {
    public void solve(int i,int[] nums,List<Integer> ds,Set<List<Integer>> ans){
        if(i==nums.length){
            ans.add(new ArrayList<>(ds));
            return;
        }
        ds.add(nums[i]);
        solve(i+1,nums,ds,ans);
        ds.remove(ds.size()-1);
        solve(i+1,nums,ds,ans);
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> ans=new HashSet<>();
        List<Integer> ds=new ArrayList<>();
        solve(0,nums,ds,ans);
        List<List<Integer>> result=new ArrayList<>(ans);
        return result;
    }
}