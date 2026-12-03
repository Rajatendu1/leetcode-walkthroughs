class Solution:
    def merge(self, intervals):
        # sort by start, so overlaps can only touch the neighbour
        intervals.sort(key=lambda p: p[0])
        merged = [intervals[0]]
        for start, end in intervals[1:]:
            last = merged[-1]
            if start <= last[1]:
                # overlap: stretch the last block, never shrink it
                last[1] = max(last[1], end)
            else:
                # gap: open a new block
                merged.append([start, end])
        return merged
