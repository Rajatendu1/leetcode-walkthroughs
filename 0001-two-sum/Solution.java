import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // value -> index of every number we have already seen
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            // the partner this number needs in order to reach the target
            int need = target - nums[i];
            // already seen the partner? then we have the answer
            if (seen.containsKey(need)) {
                return new int[] { seen.get(need), i };
            }
            // check first, store second: a number can't pair with itself
            seen.put(nums[i], i);
        }
        // the problem guarantees one answer, so we never get here
        return new int[0];
    }
}
