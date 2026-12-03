class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }
        int m = nums1.length, n = nums2.length;
        int lo = 0, hi = m;
        int half = (m + n + 1) / 2;
        while (lo <= hi) {
            int i = (lo + hi) / 2;
            int j = half - i;
            int maxL1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int minR1 = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int maxL2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int minR2 = (j == n) ? Integer.MAX_VALUE : nums2[j];
            if (maxL1 <= minR2 && maxL2 <= minR1) {
                if ((m + n) % 2 == 1) {
                    return Math.max(maxL1, maxL2);
                }
                return (Math.max(maxL1, maxL2) + Math.min(minR1, minR2)) / 2.0;
            } else if (maxL1 > minR2) {
                hi = i - 1;
            } else {
                lo = i + 1;
            }
        }
        return 0.0;
    }
}
