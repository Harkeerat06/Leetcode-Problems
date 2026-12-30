class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n= nums.length;
        int left= 0, right=0;
        int count=0, pro=1;

        while(right<n)
        {
            pro*= nums[right];

            while(left<right && pro>=k)
            {
                pro/= nums[left++];
            }

            if(pro<k)
                count+= right-left+1;
            right++;
        }
        return count;
    }
}