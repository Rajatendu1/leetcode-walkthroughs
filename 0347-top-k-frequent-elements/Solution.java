import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // count how often each number appears
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) count.merge(x, 1, Integer::sum);
        // bucket[f] holds the numbers that appear exactly f times (at most n times)
        List<Integer>[] bucket = new List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int f = e.getValue();
            if (bucket[f] == null) bucket[f] = new ArrayList<>();
            bucket[f].add(e.getKey());
        }
        int[] res = new int[k];
        int idx = 0;
        // walk from the highest frequency down until we have k numbers
        for (int f = bucket.length - 1; f > 0 && idx < k; f--) {
            if (bucket[f] == null) continue;
            for (int num : bucket[f]) {
                if (idx < k) res[idx++] = num;
            }
        }
        return res;
    }
}
