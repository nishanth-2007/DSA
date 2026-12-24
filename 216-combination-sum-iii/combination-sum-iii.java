class Solution {
    public void solve(int i,int[] a,List<Integer> ds,List<List<Integer>> ans,int k,int sum,int kk){
        if(sum==0 && k==0 && ds.size()==kk){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int pos=i;pos<a.length;pos++){
            if(a[pos]>sum) break;
            if(k==0 && sum!=0) continue;
            if(k!=0 && sum==0) continue;
            ds.add(a[pos]);
            solve(pos+1,a,ds,ans,k-1,sum-a[pos],kk);
            ds.remove(ds.size()-1);
            solve(pos+1,a,ds,ans,k+1,sum+a[pos],kk);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> ds=new ArrayList<>();
        int[] nums={1,2,3,4,5,6,7,8,9};
        int kk=k;
        solve(0,nums,ds,ans,k,n,kk);
        return ans;
    }
}