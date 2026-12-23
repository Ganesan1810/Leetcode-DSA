#define MOD 1000000007
long long power(long long x, long long y) 
{
    long long res = 1;
    x %= MOD;
    while (y > 0) 
    {
        if (y & 1)
            res = (res * x) % MOD;
        x = (x * x) % MOD;
        y >>= 1;
    }
    return res;
}
int countGoodNumbers(long long n)
{
    long long even = (n + 1) / 2;  
    long long odd  = n / 2;         
    return (int)((power(5, even) * power(4, odd)) % MOD);
}