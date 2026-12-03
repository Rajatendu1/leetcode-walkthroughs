class Solution:
    def threeSum(self, nums):
        # sort first so we can use two pointers and skip duplicates easily
        nums.sort()
        res = []
        n = len(nums)
        for i in range(n - 2):
            # nums is sorted, so once the smallest value is positive no triple can sum to 0
            if nums[i] > 0:
                break
            # skip a repeated first value so we do not output the same triple twice
            if i > 0 and nums[i] == nums[i - 1]:
                continue
            lo, hi = i + 1, n - 1
            while lo < hi:
                s = nums[i] + nums[lo] + nums[hi]
                if s < 0:
                    lo += 1  # sum too small, need a bigger number
                elif s > 0:
                    hi -= 1  # sum too big, need a smaller number
                else:
                    res.append([nums[i], nums[lo], nums[hi]])
                    lo += 1
                    hi -= 1
                    # skip repeated second values after recording a triple
                    while lo < hi and nums[lo] == nums[lo - 1]:
                        lo += 1
        return res
