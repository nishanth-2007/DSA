class Solution {
    public void solve(String op,int open,int close,List<String> ans){
        if(open==0 && close==0){
            ans.add(op);
            return;
        }
        if(open==close){
            String op1=op+"(";
            
            solve(op1,open-1,close,ans);
        }
        else if(open==0){
            String op1=op+")";
            
            solve(op1,open,close-1,ans);
        }
        else if(close==0){
            String op1=op;
            op=op+"(";
            solve(op1,open-1,close,ans);
        }
        else{
            String op1=op+"(";
            String op2=op+")";
            solve(op1,open-1,close,ans);
            solve(op2,open,close-1,ans);
        }
    }
    public List<String> generateParenthesis(int n) {
        int open=n,close=n;
        List<String> ans=new ArrayList<>();
        String op="";
        solve(op,open,close,ans);
        return ans;
    }
}