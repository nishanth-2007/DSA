class Solution {
    public double myPow(double x, int n) {
        double ans=1;
        long storedN=n;
        if(storedN<0) storedN=-storedN;
        while(storedN>0){
            if(storedN%2==1){
                ans=ans*x;
                storedN=storedN-1;
            }
            else{
                x=x*x;
                storedN=storedN/2;
            }
        }
        if(n<0) return (double) 1/ans;
        return ans;
    }
}