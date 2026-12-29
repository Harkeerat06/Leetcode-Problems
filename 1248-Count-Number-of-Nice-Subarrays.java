class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n= nums.length;
        
        HashMap<Integer, Integer> map= new HashMap<>();
        map.put(0, 1);
 
        int sum=0, count=0;

        for(int i=0; i<n; i++)
        {
            if(nums[i]%2!=0)
                sum++;

            map.put(sum, map.getOrDefault(sum, 0)+1);

            count+= map.getOrDefault(sum-k, 0);
            
            
        }
        return count;
    }
}