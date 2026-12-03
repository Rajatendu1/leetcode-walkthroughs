import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // sort first so we can use two pointers and skip duplicates easily
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            // sorted array: if the smallest value is positive, no triple can sum to 0
            if (nums[i] > 0) break;
            // skip a repeated first value so the same triple is not output twice
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int lo = i + 1, hi = n - 1;
            while (lo < hi) {
                int s = nums[i] + nums[lo] + nums[hi];
                if (s < 0) lo++;        // sum too small, need a bigger number
                else if (s > 0) hi--;   // sum too big, need a smaller number
                else {
                    res.add(Arrays.asList(nums[i], nums[lo], nums[hi]));
                    lo++; hi--;
                    // skip repeated second values after recording a triple
                    while (lo < hi && nums[lo] == nums[lo - 1]) lo++;
                }
            }
        }
        return res;
    }
}
