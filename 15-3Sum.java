class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n= nums.length;
        Arrays.sort(nums);
        List<List<Integer>> list= new ArrayList<>();

        for(int i=0; i<n; i++)
        {
            if(i>0 && nums[i-1] == nums[i])
                continue;
            
            int left= i+1, right= n-1;
        
            while(left<right)
            {
                if(nums[i] + nums[left] + nums[right] == 0)
                {
                    list.add(new ArrayList<>(Arrays.asList(nums[i], nums[left], nums[right])));

                    left++;
                    right--;

                    while(right>left && nums[right]==nums[right+1])
                        right--;
                    
                    while(left<right && nums[left]==nums[left-1])
                        left++;
                }
                else if(nums[i] + nums[left] + nums[right] < 0)
                    left++;
                else 
                    right--;
            }
        }
        return list;
    }
}