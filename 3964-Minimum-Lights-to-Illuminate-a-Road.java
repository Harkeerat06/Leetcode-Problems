class Solution {
    public int minLights(int[] arr) {
        int n= arr.length;
        if(n==1)
            return arr[0]==0 ? 1 : 0;

        int currBound= -1;

        for(int i=0; i<n; i++)
        {
            if(arr[i]!=0)
                currBound= Math.max(currBound, arr[i]+i);

            if(arr[i]==0 && i<=currBound)
                arr[i]=-1;

        }

        currBound= n;

        for(int i=n-1; i>=0; i--)
        {
            if(arr[i]!=-1&& arr[i]!=0)
                currBound= Math.min(currBound, i-arr[i]);
            
            if(arr[i]==0 && i>=currBound)
                arr[i]= -1;
        }

        int count=0, noBulb=0;

        for(int i=0; i<n; i++)
        {
            if(arr[i]==0)
            {
                noBulb++;
                continue;
            }
            count+= (noBulb+2)/3;
            noBulb=0;
        }
        return count+(noBulb+2)/3;
    }
}