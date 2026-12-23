class Solution {
    public void solve(int i,List<Integer> ds,int[] a,List<List<Integer>> ans){
        ans.add(new ArrayList<>(ds));
        for(int pos=i;pos<a.length;pos++){
            if(pos!=i && a[pos]==a[pos-1]) continue;
            ds.add(a[pos]);
            solve(pos+1,ds,a,ans);
            ds.remove(ds.size()-1);
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        solve(0,ds,nums,ans);
        return ans;
    }
}