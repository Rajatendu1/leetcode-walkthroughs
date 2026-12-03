class Solution:
    def twoSum(self, nums, target):
        # value -> index of every number we have already seen
        seen = {}
        for i, x in enumerate(nums):
            need = target - x          # the partner this number needs
            if need in seen:           # seen the partner already? done
                return [seen[need], i]
            seen[x] = i                # check first, store second
        return []                      # never reached: one answer guaranteed
