class Solution {
    public int countAtMostK(int nums[], int k, int n)
    {
        if(k<=0)
            return 0;
        
        int left=0, right=0;
        int count=0, dist=0;
        int freq[]= new int[n+1];

        while(right < n)
        {
            int curr= nums[right];
            if(freq[curr] == 0)
                dist++;
            freq[nums[right]]++;

            while(left<right && dist>k)
            {
                freq[nums[left]]--;

                if(freq[nums[left]]==0)
                    dist--;
                left++;
            }

            if(dist<=k)
                count+= right-left+1;
            right++;
        }
        return count;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        int n= nums.length;

        return countAtMostK(nums, k, n) - countAtMostK(nums, k-1, n);
    }
}