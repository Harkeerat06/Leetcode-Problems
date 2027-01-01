class Solution {
    public boolean increasingTriplet(int[] nums) {
        int n= nums.length;
        int first= Integer.MAX_VALUE;
        int second= Integer.MAX_VALUE;

        for(int i: nums)
        {
            if(i <= first)
                first= i;
            else if(i <= second)
                second= i;
            else
                return true;
        }
        return false;
    }
}

/* We do not care about the actual values so we can even keep stale value in second.
If first gets updated to a new minimum, it means second stores value still graeter than
first. So if we find a value greater than second, it means that the previous first would
be correct and we found a triplet.

Below is the implementation with 3 variables if we needed to return the triplet:

class Solution {
    public int[] increasingTriplet(int[] nums) {
        int first = -1;
        int second = -1;
        int prev = -1;

        for (int i = 0; i < nums.length; i++) {
            if (first == -1 || nums[i] <= nums[first]) {
                first = i;
            }
            else if (second == -1 || nums[i] <= nums[second]) {
                second = i;
                prev = first;
            }
            else {
                return new int[]{prev, second, i};
            }
        }

        return new int[0];
    }
}

*/