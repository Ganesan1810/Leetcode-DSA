class Solution {
    public int steps(int n,int[] dp)
    {
        if(n==1) return 1;
        if(n==2) return 2;
        if(dp[n]!=-1)
            return dp[n];
        return dp[n]=steps(n-1,dp)+steps(n-2,dp);
    }
    public int climbStairs(int n) {
        int[] dp= new int[100];
        for(int i=0;i<100;i++)
        {
            Arrays.fill(dp,-1);
        }
        return steps(n,dp);
    }
}