from collections import Counter

class Solution:
    def topKFrequent(self, nums, k):
        # count how often each number appears
        count = Counter(nums)
        # bucket[f] holds the numbers that appear exactly f times (a number appears at most n times)
        buckets = [[] for _ in range(len(nums) + 1)]
        for num, f in count.items():
            buckets[f].append(num)
        res = []
        # walk from the highest frequency down until we have k numbers
        for f in range(len(buckets) - 1, 0, -1):
            for num in buckets[f]:
                res.append(num)
                if len(res) == k:
                    return res
        return res
