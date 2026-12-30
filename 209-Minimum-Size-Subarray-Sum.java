class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n= nums.length, minLen= n+1;
        int left=0, right=0, sum=0;

        for(int i=0; i<n; i++)
        {
            sum+= nums[right];

            while(left<=right && sum >= target)
            {
                minLen= Math.min(minLen, right-left+1);
                sum-= nums[left];
                left++;
            }
            right++;
        }
        return minLen==n+1 ? 0 : minLen;
    }
}