class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum=0;
        int streak=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                streak++;
            }
            else{
                streak=1;
            }
            sum+=streak;
        }
        return sum;
    }
}