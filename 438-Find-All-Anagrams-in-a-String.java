class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        if(s.length()<p.length())
            return new ArrayList<Integer>();
            
        ArrayList<Integer> list= new ArrayList<>();
        int freq[]= new int[26];
        int mm= 0;

        for(int i=0; i<p.length(); i++)
        {
            // handle p
            int idx= p.charAt(i) - 'a';

            if(freq[idx]==0)
                mm++;
            else if(freq[idx]==-1)
                mm--;
            
            freq[idx]++;
            
            // handle s
            idx= s.charAt(i) - 'a';

            if(freq[idx]==1)
                mm--;
            else if(freq[idx]==0)
                mm++;

            freq[idx]--;
        }

        int left=0, right=p.length()-1, idx;
        while(true)
        {
            if(mm==0)
                list.add(left);
            
            // remove left char
            idx= s.charAt(left)- 'a';
            if(freq[idx]==-1)
                mm--;               // freq becomes 0 on removing left char
            else if(freq[idx]==0)
                mm++;               // freq becomes non-zero on removing left char
            
            freq[idx]++;
            left++;


            // add right char
            right++;
            if(right==s.length())
                break;
            idx= s.charAt(right) - 'a';

            if(freq[idx]==0)
                mm++;               // freq becomes non-zero on adding right char
            else if(freq[idx]==1)
                mm--;
            
            freq[idx]--;
        }
        
        return list;
    }
}