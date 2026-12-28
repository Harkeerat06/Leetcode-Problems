class Solution {
    public int getValidStart(int arr[], int i, int n)
    {
        while(i<n-1 && arr[i+1] <= arr[i])
            i++;
        
        return i;
    }

    public int getBase(int arr[], int i, int n)
    {
        while(i<n-1 && arr[i+1] < arr[i])
            i++;

        return i;
    }

    public int longestMountain(int[] arr) {
        int n= arr.length;
        if(n<3)
            return 0;

        int maxLen=0;

        int i= getValidStart(arr, 0, n);
        int left=i;
        i++;

        while(i<n)
        {
            if(arr[i] > arr[i-1])
            {
                i++;
            }
            else if(arr[i] < arr[i-1])
            {
                int right= getBase(arr, i, n);
                
                if(right-left+1 > 2)
                    maxLen= Math.max(maxLen, right-left+1);

                i= getValidStart(arr, i, n);
                left= i;
                i++;
            }
            else
            {
                i= getValidStart(arr, i, n);
                left= i;
                i++;
            }
        }
        return maxLen;
    }
}