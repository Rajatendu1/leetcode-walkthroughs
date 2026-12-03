import java.util.*;

class Solution {
    public int subarraySum(int[] nums, int k) {
        // seen.get(p) = how many prefixes so far have sum p
        Map<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1);  // the empty prefix
        int prefix = 0, count = 0;
        for (int x : nums) {
            prefix += x;
            // a subarray ending here sums to k if an earlier prefix equals prefix - k
            count += seen.getOrDefault(prefix - k, 0);
            seen.merge(prefix, 1, Integer::sum);
        }
        return count;
    }
}
