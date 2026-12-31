class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        ArrayList<Integer> res = new ArrayList<>();
        for(int i=deck.length-1;i>=0;i--)
        {
            if(!res.isEmpty())
                res.add(0,res.remove(res.size()-1));
            res.add(0,deck[i]);
        }
        for(int i=0;i<deck.length;i++)
        {
            deck[i]=res.get(i);
        }
        return deck;
        
    }
}