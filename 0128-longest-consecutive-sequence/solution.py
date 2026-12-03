class Solution:
    def longestConsecutive(self, nums):
        # a set gives O(1) lookups
        seen = set(nums)
        best = 0
        for x in seen:
            # only start counting from the beginning of a run: x - 1 must be missing
            if x - 1 not in seen:
                y = x
                while y + 1 in seen:
                    y += 1  # walk up the run
                best = max(best, y - x + 1)
        return best
