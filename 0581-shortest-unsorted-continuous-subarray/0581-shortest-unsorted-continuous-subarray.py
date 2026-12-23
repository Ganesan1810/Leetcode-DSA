class Solution:
    def findUnsortedSubarray(self, nums: list[int]) -> int:
        arr=sorted(nums)
        if nums==arr:
            return 0
        left =0
        right=len(nums)-1
        while nums[left]==arr[left]:
            left+=1
        while nums[right]==arr[right]:
            right-=1
        return right - left +1