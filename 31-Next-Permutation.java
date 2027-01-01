class Solution {
    public void sortAscending(int nums[], int left, int right)
    {
        while(left<right)
        {
            int temp= nums[left];
            nums[left]= nums[right];
            nums[right]= temp;
            left++;
            right--;
        }
    }

    public void nextPermutation(int[] nums) {
        int n= nums.length;
        if(n==1)
            return;

        // start from end and find the first index where (i+1)>i
        int i= n-2;
        
        while(i>=0 && nums[i] >= nums[i+1])
            i--;
        
        if(i==-1)
        {
            sortAscending(nums, 0, n-1);
            return;
        }

        int replaceIdx= i;
        int nextGreater= i+1;
        while(i<n)
        {
            if(nums[i]>nums[replaceIdx] && nums[i]<=nums[nextGreater])
                nextGreater= i;
            i++;
        }

        int temp= nums[replaceIdx];
        nums[replaceIdx]= nums[nextGreater];
        nums[nextGreater]= temp;

        sortAscending(nums, replaceIdx+1, n-1);
    }
}