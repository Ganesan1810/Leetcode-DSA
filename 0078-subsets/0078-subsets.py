class Solution:
    def subsets(self, nums: list[int]) -> list[list[int]]:
        result = [[]]
        for num in nums:
            temp=[]
            for sub in result:
                temp.append(sub+[num])
            result.extend(temp)
        return result