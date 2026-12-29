class Solution {
    public int helper(int mask, int n, int pre[], int dp[], int score[])
    {
        if((mask ^ ((1<<n)-1)) == 0)
            return 0;
            
        if(dp[mask] != -1)
            return dp[mask];

    
        int pos= Integer.bitCount(mask) + 1;

        for(int i=0; i<n; i++)
        {
            // check if curr node is processed
            if(((mask & (1<<i)) > 0))
                continue;
            
            // continue if mask does not equal pre[mask]
            if((mask & pre[i]) != pre[i])
                continue;
            
            int newMask= mask | (1<<i);

            dp[mask]= Math.max(dp[mask], score[i]*pos + helper(newMask, n, pre, dp, score));
        }
        return dp[mask];
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        int pre[]= new int[n];

        for(int arr[]: edges)
        {
            int u= arr[0];
            int v= arr[1];

            pre[v]|= (1<<u);
        }

        int dp[]= new int[1<<n];
        Arrays.fill(dp, -1);

        return helper(0, n, pre, dp, score);
    }
}