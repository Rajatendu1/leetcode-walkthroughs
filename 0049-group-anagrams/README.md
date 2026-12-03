# 49. Group Anagrams (Medium)

Problem: https://leetcode.com/problems/group-anagrams/

Idea: Give every word a signature that is the same for all its anagrams (sorted letters), and group words in a hash map by that signature. Time O(n k log k) with sorted keys, extra space O(n k).

Files: `Solution.java`, `solution.py` (both pass randomized tests against a brute-force checker in a local test run).

Video: https://youtu.be/3rY9h4UFyOM
