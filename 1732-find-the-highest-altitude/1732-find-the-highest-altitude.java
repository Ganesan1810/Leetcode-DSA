class Solution {
    public int largestAltitude(int[] gain) {
        int max_altitude=0;
        int curr_altitude=0;

        for(int x : gain)
        {
            curr_altitude+=x;
            max_altitude=Math.max(max_altitude,curr_altitude);
        }
        return max_altitude;

    }
}