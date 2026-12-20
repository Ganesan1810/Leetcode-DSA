class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum=0;
        int ratio=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
                ratio++;
            else
                ratio=1;

            sum+=ratio;
        }
        return sum;
    }
}