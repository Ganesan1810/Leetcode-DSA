class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder res = new StringBuilder();
        int len1=word1.length();
        int len2=word2.length();
        for(int i=0;i<len1 || i<len2;i++)
        {
            if(i<len1)
            {
                res.append(word1.charAt(i));
            }
            if(i<len2)
            {
                res.append(word2.charAt(i));
            }
        }
        return res.toString();
        
    }
}