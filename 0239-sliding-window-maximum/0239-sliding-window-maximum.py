class Solution:
    def maxSlidingWindow(self, nums: List[int], k: int) -> List[int]:
        q = []
        result = []
        start = 0

        for i in range(len(nums)):
            if start < len(q) and q[start] <= i-k:
                start += 1
            while start < len(q) and nums[q[-1]] <= nums[i]:
                q.pop()
            q.append(i)
            if i >= k-1:
                result.append(nums[q[start]])
        return result