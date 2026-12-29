class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n= nums.length;
        int sum=0;

        HashMap<Integer, Integer> map= new HashMap<>();
        map.put(0, -1);

        for(int i=0; i<n; i++)
        {
            sum+= nums[i];
            int rem= ((sum%k)+k)%k;
            
            int idx= map.getOrDefault(rem, i);

            if(i-idx > 1)
                return true;
            
            if(!map.containsKey(rem))
                map.put(rem, i);
        }
        return false;
    }
}