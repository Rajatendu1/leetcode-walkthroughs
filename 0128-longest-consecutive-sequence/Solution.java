import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {
        // a set gives O(1) lookups
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) seen.add(x);
        int best = 0;
        for (int x : seen) {
            // only start counting at the beginning of a run: x - 1 must be missing
            if (!seen.contains(x - 1)) {
                int y = x;
                while (seen.contains(y + 1)) y++;  // walk up the run
                best = Math.max(best, y - x + 1);
            }
        }
        return best;
    }
}
