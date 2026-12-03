class Solution:
    def subarraySum(self, nums, k):
        # seen[p] = how many prefixes so far have sum p
        seen = {0: 1}  # the empty prefix
        prefix = 0
        count = 0
        for x in nums:
            prefix += x
            # a subarray ending here sums to k if some earlier prefix equals prefix - k
            count += seen.get(prefix - k, 0)
            seen[prefix] = seen.get(prefix, 0) + 1
        return count
