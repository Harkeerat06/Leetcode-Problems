class Solution {
    public int countAtMostK(int nums[], int k, int n)
    {
        if(k<0)
            return 0;
            
        int left= 0, right= 0;
        int sum=0, count=0;

        while(right<n)
        {
            sum+= nums[right];
            
            while(left<n && sum>k)
            {
                sum-= nums[left];
                left++;
            }
            if(left==n)
                break;

            count+= right-left+1;
            right++;
        }
        return count;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        int n= nums.length;

        return countAtMostK(nums, goal, n) - countAtMostK(nums, goal-1, n);
    }
}