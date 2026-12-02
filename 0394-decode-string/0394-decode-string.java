class Solution {
    public String decodeString(String s) {

        while(s.contains("]"))
        {
            int close=s.indexOf(']');
            int open=s.lastIndexOf('[',close);
            int start=open-1;

            while(start>=0 && Character.isDigit(s.charAt(start)))
            {
                start--;
            }
            int k=Integer.parseInt(s.substring(start+1,open));
            String str=s.substring(open+1,close);

            StringBuilder sb = new StringBuilder();
            for(int i=0;i<k;i++)
            {
                sb.append(str);
            }
            s=s.substring(0,start+1) + sb.toString() + s.substring(close+1);

        }
        return s;
        
    }
}