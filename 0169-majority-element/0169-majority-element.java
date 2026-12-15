class Solution {
    public int majorityElement(int[] nums) {
    //solution 1
    // Arrays.sort(nums);
    // return nums[nums.length/2];
    //solution 2
    // int n=nums.length;
    // for(int i=0;i<n;i++)
    // {
    //     int count=0;
    //     for(int j=0;j<n;j++)
    //     {
    //         if(nums[i]==nums[j])
    //         {
    //             ++count;
    //         }
    //     }
    //     if(count>n/2)
    //         return nums[i];
    // }
    // return -1;
    int n=nums.length;
   HashMap<Integer,Integer> map=new HashMap<>();
   for(int ele:nums)
   {
        map.put(ele,map.getOrDefault(ele,0)+1);
        if(map.get(ele)>n/2)
            return ele;
   }
   return -1;
}
}