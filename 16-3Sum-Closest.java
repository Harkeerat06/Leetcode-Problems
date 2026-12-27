class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n= nums.length;
        int closest= Integer.MAX_VALUE, sum=-1;

        for(int i=0; i<n; i++)
        {
            int left= i+1, right= n-1;

            while(left<right)
            {
                int currSum= nums[i] + nums[left] + nums[right];

                if(closest > Math.abs(target - currSum))
                {
                    sum= currSum;
                    closest= Math.abs(target-currSum);
                }
                if(currSum<target)
                    left++;
                else 
                    right--;
            }
        }
        return sum;
    }
}