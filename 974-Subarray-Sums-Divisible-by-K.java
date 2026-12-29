class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n= nums.length;
        int count=0, sum=0;

        HashMap<Integer, Integer> map= new HashMap<>();
        map.put(0, 1);

        for(int i=0; i<n; i++)
        {
            sum+= nums[i];
            int rem= ((sum%k)+k)%k;

            count+= map.getOrDefault(rem, 0);
            
            map.put(rem, map.getOrDefault(rem, 0)+1);
        }   
        return count;
    }
}