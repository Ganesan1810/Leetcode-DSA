class Solution {
    public boolean uniqueOccurrences(int[] arr) 
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:arr)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        HashSet<Integer> freq = new HashSet<>();
        for(int occur : map.values())
        {
            if(freq.contains(occur))
                return false;
            freq.add(occur);
        }
        return true;
        
    }
}