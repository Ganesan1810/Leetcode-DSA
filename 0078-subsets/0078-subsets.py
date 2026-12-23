class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        result=[[]]
        for num in nums:
            result+=[sub+[num] for sub in result]
        return result