class Solution {
    public int maxProduct(int[] nums) {
        int n= nums.length;
        int max_here= nums[0], min_here= nums[0], global_max= max_here, global_min= min_here, temp_max= max_here;

        for(int i=1; i<n; i++)
        {
            max_here= Math.max(nums[i], Math.max(nums[i]*max_here, nums[i]*min_here));
            min_here= Math.min(nums[i], Math.min(nums[i]*temp_max, nums[i]*min_here));

            temp_max= max_here;
            global_max= Math.max(global_max, max_here);
        }
        return global_max;
    }
}