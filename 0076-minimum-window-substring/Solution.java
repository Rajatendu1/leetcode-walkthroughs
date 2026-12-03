import java.util.*;

class Solution {
    public String minWindow(String s, String t) {
        if (t.length() == 0 || t.length() > s.length()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int missing = t.length();  // how many needed characters the window still lacks
        int bestL = 0, bestLen = Integer.MAX_VALUE, l = 0;
        for (int r = 0; r < s.length(); r++) {
            // grow the window to the right
            if (need[s.charAt(r)] > 0) missing--;
            need[s.charAt(r)]--;
            // when nothing is missing, shrink from the left as far as possible
            while (missing == 0) {
                if (r - l + 1 < bestLen) { bestL = l; bestLen = r - l + 1; }
                need[s.charAt(l)]++;
                if (need[s.charAt(l)] > 0) missing++;  // we just dropped a needed character
                l++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
    }
}
