class Solution {
    public int jump(int[] nums) {
        int n= nums.length;
        int count=0, currEnd= 0;
        int farthest= nums[0];

        for(int i=0; i<n; i++)
        {
            farthest= Math.max(farthest, nums[i]+i);
            if(i==n-1)
                return count;

            if(i==currEnd)
            {
                currEnd= farthest;
                count++;
            }
        }
        return count;
    }
}