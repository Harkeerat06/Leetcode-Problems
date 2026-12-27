class Solution {
    public int maxSubArray(int[] nums) {
        int n= nums.length;
        int maxSum=nums[0], sum=nums[0];

        for(int i=1; i<n; i++)
        {
            sum= Math.max(sum+nums[i], nums[i]);

            maxSum= Math.max(maxSum, sum);
        }
        return maxSum;
    }
}