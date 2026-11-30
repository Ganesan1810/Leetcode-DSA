class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int Max_candy=0;
        for(int num : candies)
        {
            Max_candy=Math.max(Max_candy,num);
        }
        ArrayList<Boolean> res = new ArrayList<>();
        for(int kid :candies)
        {
            if(kid + extraCandies >= Max_candy)
            {
                res.add(true);
            }
            else{
                res.add(false);
            }
        }
        return res;
        
    }
}