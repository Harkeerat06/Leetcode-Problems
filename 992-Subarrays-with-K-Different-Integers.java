class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int n = nums.length;
        int freq[] = new int[n + 1];

        int left = 0, right = 0;
        int distinct = 0;
        int prefix = 0;
        int ans = 0;

        while (right < n) {

            // Expand window
            if (freq[nums[right]] == 0)
                distinct++;

            freq[nums[right]]++;

            // Shrink if distinct exceeds k
            while (distinct > k) {
                freq[nums[left]]--;

                if (freq[nums[left]] == 0)
                    distinct--;

                left++;
                prefix = 0;
            }

            // Find the earliest last occurrence
            if (distinct == k) {

                while (freq[nums[left]] > 1) {
                    freq[nums[left]]--;
                    left++;
                    prefix++;
                }

                ans += prefix + 1;
            }

            right++;
        }

        return ans;
    }
}