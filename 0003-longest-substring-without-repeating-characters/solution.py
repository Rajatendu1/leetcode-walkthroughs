class Solution:
    def lengthOfLongestSubstring(self, s):
        last = {}        # last index where each character was seen
        left = 0         # left edge of the window
        best = 0         # longest valid window so far
        for right, c in enumerate(s):
            # seen inside the window? jump left past that spot
            if c in last and last[c] >= left:
                left = last[c] + 1
            last[c] = right                    # remember the newest position
            best = max(best, right - left + 1) # window size right now
        return best
