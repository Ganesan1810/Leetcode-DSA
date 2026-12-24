class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        m = len(mat)
        n = len(mat[0])
        dig=[[] for i in range(m+n-1)]
        res = []

        for i in range(m):
            for j in range(n):
                dig[i+j].append(mat[i][j])
        for i in range(len(dig)):
            if i%2==0:
                dig[i].reverse()
            res.extend(dig[i])
        return res
            