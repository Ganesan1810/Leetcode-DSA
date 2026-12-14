class Solution {
    public int helper(int arr[],int gh){
        int total_hours=0;
        for(int i=0;i<arr.length;i++)
        {
            total_hours+=Math.ceil(arr[i]+gh-1)/gh;
        }
        return total_hours;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int left=1,right=0;
        for(int n:piles)
        {
            right=Math.max(right,n);
        }
        
        while(left<=right)
        {
            int mid=(left+right)/2;
            int total_hour=helper(piles,mid);
            if(total_hour<=h)
            {
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    
        
    }
}