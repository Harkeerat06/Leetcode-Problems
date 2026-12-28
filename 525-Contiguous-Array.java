class Solution {
    public int findMaxLength(int[] nums) {
        int n= nums.length;
        int arr[]= new int[n];
        HashMap<Integer, Integer> map= new HashMap<>();

        for(int i=0; i<n; i++)
        {
            if(nums[i]==0)
                arr[i]= -1;
            else
                arr[i]= 1;
        }

        int maxLen= 0, sum=0;
        map.put(0, -1);

        for(int i=0; i<n; i++)
        {
            sum+= arr[i];

            int len= i - map.getOrDefault(sum, i);
            maxLen= Math.max(maxLen, len);

            if(!map.containsKey(sum))
                map.put(sum, i);
        }
        return maxLen;
    }
}