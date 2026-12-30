class Solution {
    public int maxScore(int[] nums, int k) {
        int n= nums.length;

        int prefix[]= new int[n+1];
        int suffix[]= new int[n+1];

        for(int i=1; i<n; i++)
        {
            prefix[i]= prefix[i-1]+nums[i-1];
        }
        for(int i=n-1; i>=0; i--)
        {
            suffix[i]= suffix[i+1]+nums[i];
        }

        int max= 0, sum=0;

        for(int i=0; i<=k; i++)
        {
            sum= prefix[i];
            sum+= suffix[n-(k-i)];

            max= Math.max(max, sum);
        }
        return max;
    }
}