class Solution {
    public int maxProfit(int[] nums) {
        int n= nums.length;
        int min= nums[0], sum=0;
        
        for(int i=1; i<n; i++)
        {
            if(nums[i] < min)
            {
                min= nums[i];
            }
            else
                sum= Math.max(sum, nums[i]-min);
        }
        return sum;
    }
}