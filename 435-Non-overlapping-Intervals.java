class Solution {
    public int eraseOverlapIntervals(int[][] nums) {
        Arrays.sort(nums, (a,b) -> Integer.compare(a[1], b[1]));

        int n= nums.length, count=0;
        int prevEnd= nums[0][1];

        for(int i=1; i<n; i++)
        {
            if(nums[i][0] < prevEnd)
                count++;
            else
                prevEnd= nums[i][1];
        }
        return count;
    }
}