class Solution {
    public int maxProfit(int[] nums) {
        int n= nums.length;
        int sum=0;

        for(int i=1; i<n; i++)
        {
            if(nums[i] > nums[i-1])
                sum+= nums[i] - nums[i-1];
        }
        return sum;
    }
}