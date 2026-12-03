import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        // sort by start, so overlaps can only touch the neighbour
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] last = merged.get(merged.size() - 1);
            if (intervals[i][0] <= last[1]) {
                // overlap: stretch the last block, never shrink it
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                // gap: open a new block
                merged.add(intervals[i]);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }
}
