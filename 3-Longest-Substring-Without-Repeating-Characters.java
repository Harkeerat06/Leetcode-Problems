class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n= s.length();
        int freq[]= new int[128];

        int left=0, right=0;
        int maxLen=0;

        while(right<n)
        {
            int chIdx= s.charAt(right);

            while(left<n && freq[chIdx]>0)
            {
                int remIdx= s.charAt(left);
                freq[remIdx]--;
                left++;
            }
            
            freq[chIdx]++;
            maxLen= Math.max(maxLen, right-left+1);
            right++;
        }
        return maxLen;
    }
}