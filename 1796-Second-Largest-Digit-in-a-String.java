class Solution {
    public int secondHighest(String s) {
        int sec=-1, first= -1;
        int n= s.length();


        for(int i=0; i<n; i++)
        {
            char ch= s.charAt(i);

            if(Character.isLetter(ch))
                continue;
            
            int num= ch-'0';

            if(first==-1 || num > first)
            {
                sec= first;
                first= num;
            }
            else if(num!=first && num>sec)
            {
                sec= num;
            }
        }
        return sec;
    }
}