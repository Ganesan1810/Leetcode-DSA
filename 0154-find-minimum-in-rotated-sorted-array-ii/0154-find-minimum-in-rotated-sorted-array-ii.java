class Solution {
    public int findMin(int[] nums) {
        int min_val=Integer.MAX_VALUE;
        for(int n:nums)
        {
            min_val=Math.min(min_val,n);
        }
        return min_val;
    }
}