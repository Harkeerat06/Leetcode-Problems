class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int minSum= Integer.MAX_VALUE;
        int prefix[]= new int[nums.size()+1];
        int n= prefix.length-1;

        for(int i=1; i<=n; i++)
        {
            prefix[i]= prefix[i-1] + nums.get(i-1);
        }

        
        for(int len= l; len<=r; len++)
        {
            int i=0, j=len;
            while(j<=n)
            {
                int sum= prefix[j] - prefix[i];
                if(sum>0)
                    minSum= Math.min(minSum, sum);
                i++;
                j++;
            }
        }
        if(minSum == Integer.MAX_VALUE)
            return -1;
        return minSum;
    }
}