class Solution {
    public boolean carPooling(int[][] trips, int cap) {
        Arrays.sort(trips, (a,b) -> {
            if(a[1] == b[1])
                return Integer.compare(a[2], b[2]);
            return Integer.compare(a[1], b[1]);
        });

        int count=0, idx=0, n= trips.length;
        int drop[]= new int[1001];

        for(int i=trips[0][1]; i<=1000; i++)
        {
            count-= drop[i];

            while(idx<n && trips[idx][1] == i)
            {
                int psg= trips[idx][0], src= trips[idx][1], dest= trips[idx][2];
                drop[dest]+= psg;
                count+= psg;

                if(count > cap)
                    return false;
                
                idx++;
            }
        }
        return true;
    }
}