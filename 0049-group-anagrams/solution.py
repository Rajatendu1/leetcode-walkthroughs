from collections import defaultdict


class Solution:
    def groupAnagrams(self, strs):
        groups = defaultdict(list)       # signature -> words sharing it
        for word in strs:
            key = "".join(sorted(word))  # eat, tea, ate -> "aet"
            groups[key].append(word)     # same signature, same bin
        return list(groups.values())     # each bin is one group
