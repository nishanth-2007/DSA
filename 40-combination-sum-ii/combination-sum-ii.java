class Solution {
    public void solve(int i,List<Integer> ds,int[] a,int t,List<List<Integer>> ans){
        if(t==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int pos=i;pos<a.length;pos++){
            if(pos>i && a[pos]==a[pos-1]) continue;
            if(t<a[pos]) break;

            ds.add(a[pos]);
            solve(pos+1,ds,a,t-a[pos],ans);
            ds.remove(ds.size()-1);
        }

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        Arrays.sort(candidates);
        solve(0,ds,candidates,target,ans);
        return ans;
    }
}