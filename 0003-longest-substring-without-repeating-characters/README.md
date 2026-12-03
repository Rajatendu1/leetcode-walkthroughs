# 3. Longest Substring Without Repeating Characters (Medium)

Problem: https://leetcode.com/problems/longest-substring-without-repeating-characters/

Idea: Sliding window. Store the last index of each character. When a character repeats inside the window, move the left edge just past its previous position. Time O(n), extra space O(min(n, alphabet)).

Files: `Solution.java`, `solution.py` (both pass randomized tests against a brute-force checker in a local test run).

Video: https://youtu.be/FvvMUYj7onk
