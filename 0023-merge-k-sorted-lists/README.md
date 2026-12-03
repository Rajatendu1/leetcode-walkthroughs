# 23. Merge k Sorted Lists (Hard)

Keep one node from each list in a min-heap; repeatedly pop the smallest, stitch it on, and push its successor.

- Time: O(n log k)
- Space: O(k)
- Solutions: [Solution.java](Solution.java), [solution.py](solution.py)

Both solutions pass randomized tests against a brute-force checker (local test run). Video: see the channel https://www.youtube.com/@rajatendudey
