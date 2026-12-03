import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        // last index where each character was seen
        Map<Character, Integer> last = new HashMap<>();
        int left = 0;   // left edge of the window
        int best = 0;   // longest valid window so far
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // seen inside the window? jump left past that spot
            if (last.containsKey(c) && last.get(c) >= left) {
                left = last.get(c) + 1;
            }
            // remember the newest position, then measure the window
            last.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
