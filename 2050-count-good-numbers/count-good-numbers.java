class Solution {
    public long solve(long base,long pow,int mod){
        long result=1;
        while(pow>0){
            if(pow%2==1){
                result=(result*base)%mod;
                pow=pow-1;
            }
            else{
                base=(base*base)%mod;
                pow=pow/2;
            }
        }
        return result;
    }
    public int countGoodNumbers(long n) {
        long oddCnt=n/2;
        long evenCnt=n-n/2;
        int mod=1000000007;
        long oddMul=solve(4,oddCnt, mod);
        long evenMul=solve(5,evenCnt, mod);
        return (int)((oddMul*evenMul)%mod);
    }
}