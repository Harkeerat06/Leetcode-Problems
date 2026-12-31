class Solution {
    public String minWindow(String s, String t) {
        int slen= s.length(), tlen= t.length();

        if(slen<tlen)
            return "";

        int mm=0;
        int tf[]= new int[128];

        // tlen decreases
        for(int i=0; i<tlen; i++)
        {
            tf[t.charAt(i)]++;
            if(tf[t.charAt(i)] == 1)
                mm++;
        }

        int left=0, right= 0;
        String ans="";
        int minLen= slen+1;
        int sf[]= new int[128];

        while(right<slen)
        {
            // increase window till mm!=0
            while(right<slen && mm!=0)
            {
                char ch= s.charAt(right);
                sf[ch]++;

                if(tf[ch]>0 && sf[ch]==tf[ch])
                    mm--;
                right++;
            }

            // decrease till window is valid
            while(left<right && mm==0)
            {
                if(minLen > right-left)
                {
                    minLen= right-left;
                    ans= s.substring(left, right);
                }

                char remCh= s.charAt(left);
                if(tf[remCh]>0 && sf[remCh]==tf[remCh])
                    mm++;
                
                sf[remCh]--;
                left++;
            }
        }
        return minLen==slen+1 ? "" : ans;
    }
}