class Solution {
    public int trap(int[] arr) {
        int n= arr.length;

        int gmax= -1, gmaxIdx=-1;

        for(int i=0; i<n; i++)
        {
            if(arr[i] > gmax)
            {
                gmax= arr[i];
                gmaxIdx= i;
            }
        }        

        int currMax= -1, water=0;

        // start loop from left upto gmax
        for(int i=0; i<gmaxIdx; i++)
        {
            currMax= Math.max(arr[i], currMax);

            water+= currMax-arr[i];
        }

        currMax= -1;

        for(int i=n-1; i>gmaxIdx; i--)
        {
            currMax= Math.max(arr[i], currMax);

            water+= currMax-arr[i];
        }

        return water;
    }
}