from collections import Counter

class Solution:
    def minWindow(self, s, t):
        if not t or len(t) > len(s):
            return ""
        need = Counter(t)
        missing = len(t)  # how many needed characters the window still lacks
        best_l, best_len = 0, float('inf')
        l = 0
        for r, ch in enumerate(s):
            # grow the window to the right
            if need[ch] > 0:
                missing -= 1
            need[ch] -= 1
            # when nothing is missing, shrink from the left as far as possible
            while missing == 0:
                if r - l + 1 < best_len:
                    best_l, best_len = l, r - l + 1
                need[s[l]] += 1
                if need[s[l]] > 0:
                    missing += 1  # we just dropped a needed character
                l += 1
        return "" if best_len == float('inf') else s[best_l:best_l + best_len]
