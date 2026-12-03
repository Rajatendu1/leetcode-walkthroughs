from typing import List

class Solution:
    def findMedianSortedArrays(self, nums1: List[int], nums2: List[int]) -> float:
        if len(nums1) > len(nums2):
            nums1, nums2 = nums2, nums1
        m, n = len(nums1), len(nums2)
        lo, hi = 0, m
        half = (m + n + 1) // 2
        while lo <= hi:
            i = (lo + hi) // 2
            j = half - i
            max_l1 = nums1[i - 1] if i > 0 else float("-inf")
            min_r1 = nums1[i] if i < m else float("inf")
            max_l2 = nums2[j - 1] if j > 0 else float("-inf")
            min_r2 = nums2[j] if j < n else float("inf")
            if max_l1 <= min_r2 and max_l2 <= min_r1:
                if (m + n) % 2 == 1:
                    return max(max_l1, max_l2)
                return (max(max_l1, max_l2) + min(min_r1, min_r2)) / 2
            elif max_l1 > min_r2:
                hi = i - 1
            else:
                lo = i + 1
        return 0.0
