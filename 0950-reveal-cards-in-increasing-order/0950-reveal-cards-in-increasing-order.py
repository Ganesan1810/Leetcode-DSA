class Solution:
    def deckRevealedIncreasing(self, deck: list[int]) -> list[int]:
        deck.sort(reverse=True)
        print(deck)
        res=[]
        for num in deck:
            if res:
                res.insert(0,res.pop())
            res.insert(0,num)
        return res
     
        