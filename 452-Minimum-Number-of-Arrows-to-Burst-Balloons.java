class Solution {
    public int findMinArrowShots(int[][] nums) {
        Arrays.sort(nums, (a,b)-> Integer.compare(a[0], b[0]));

        int count=1, n= nums.length;;
        int end= nums[0][1];

        for(int i=1; i<n; i++)
        {
            if(nums[i][0] > end)
            {
                end= nums[i][1];
                count++;
            }
            else
            {
                end= Math.min(end, nums[i][1]);
            }
        }
        return count;
    }
}