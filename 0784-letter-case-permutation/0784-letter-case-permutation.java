class Solution {
   public void permutation(char[] ch , int i, ArrayList<String> res)
    {
       if(i==ch.length)
       {
        res.add(new String(ch));
        return;
       }
       if(Character.isLetter(ch[i]))
       {
          ch[i]=Character.toLowerCase(ch[i]);
          permutation(ch,i+1,res);
          ch[i]=Character.toUpperCase(ch[i]);
          permutation(ch,i+1,res);
       }
       else
            permutation(ch,i+1,res);
    }

    public List<String> letterCasePermutation(String s) {

        ArrayList<String> res = new ArrayList<>();
        permutation(s.toCharArray(),0,res);
        return res;

    }
}