/* For decreasing slope, we always set current value=1 and increment all previous values till peak(excluded) by 1.*/

class Solution {
    public int candy(int[] nums) {
        int n = nums.length;
        int count = 1, prev = 1;
        int peak = 0, peakCandy = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] > nums[i-1]) {
                prev++;
                count += prev;

                peak = i;
                peakCandy = prev;
            }
            else if (nums[i] == nums[i-1]) {
                prev = 1;
                count++;

                peak = i;
                peakCandy = 1;
            }
            else {
                // count how many values till peak need an increase excluding peak
                int down = i - peak;
                count += down;

                // check if peak also needs an increment
                if (down >= peakCandy)      
                    count++;

                prev = 1;
            }
        }
        return count;
    }
}