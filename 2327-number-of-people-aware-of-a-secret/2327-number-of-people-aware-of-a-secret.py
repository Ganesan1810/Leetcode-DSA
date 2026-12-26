class Solution:
    def peopleAwareOfSecret(self, n: int, delay: int, forget: int) -> int:
        mod = 10**9+7
        dp=[0]*(n+1)
        dp[1]=1
        share=0
        for i in range(2,n+1):
            if i > delay:
                share+=dp[i-delay]
            if i > forget:
                share-=dp[i-forget]
            share%=mod
            dp[i]=share
        return sum(dp[n-forget+1:]) % mod
        