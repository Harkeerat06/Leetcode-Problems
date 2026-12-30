class Solution {
    public int longestOnes(int[] nums, int k) {
        int n= nums.length; 
        int left=0, right=0;
        int c0=0, maxLen=0;

        while(right<n)
        {
            if(nums[right] == 0)
                c0++;
            
            while(left<=right && c0>k)
            {
                if(nums[left]==0)
                    c0--;
                left++;
            }

            maxLen= Math.max(maxLen, right-left+1);
            right++;
        }
        return maxLen;
    }
}