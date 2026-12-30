class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int s1len= s1.length(), s2len= s2.length();
        if(s1len>s2len)
            return false;

        int freq[]= new int[26];
        int mm= 0;

        for(int i=0; i<s1len; i++)
        {   
            // s1 decreases freq
            int idx= s1.charAt(i)-'a';

            if(freq[idx]==0)
                mm++;
            else if(freq[idx]==1)
                mm--;
            
            freq[idx]--;

            // s2 increases freq
            idx= s2.charAt(i)-'a';

            if(freq[idx]==-1)
                mm--;
            else if(freq[idx]==0)
                mm++;
            
            freq[idx]++;
        }

        if(mm==0)
            return true;

        int left=0, right= s1len-1;

        while(true)
        {
            // decrease freq of left char
            int idx= s2.charAt(left) - 'a';
            if(freq[idx]==1)
                mm--;
            else if(freq[idx]==0)
                mm++;
            
            freq[idx]--;
            left++;

            // inc freq of right char
            right++;
            if(right==s2len)
                break;
            idx= s2.charAt(right)-'a';

            if(freq[idx]==-1)
                mm--;
            else if(freq[idx]==0)
                mm++;

            freq[idx]++;

            if(mm==0)
                return true;
        }
        return false;
    }
}