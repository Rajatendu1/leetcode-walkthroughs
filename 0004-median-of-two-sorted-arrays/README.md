# 4. Median of Two Sorted Arrays (Hard)

Problem: https://leetcode.com/problems/median-of-two-sorted-arrays/

Idea: do not merge. Binary search where to cut the shorter array so that the left halves of both arrays hold half the numbers and every left value is at most every right value. Time O(log min(m, n)), extra space O(1).

Files: `Solution.java`, `solution.py` (both submitted on LeetCode, all test cases passed).

Video: https://youtu.be/pOQCnJZ-pBs
