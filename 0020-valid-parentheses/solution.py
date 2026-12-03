class Solution:
    def isValid(self, s):
        if len(s) % 2:               # odd length can never pair up
            return False
        # each closer maps to the opener it needs
        pair = {')': '(', ']': '[', '}': '{'}
        stack = []                   # openers still waiting for a partner
        for c in s:
            if c in pair:            # closer: the top must match it
                if not stack or stack.pop() != pair[c]:
                    return False
            else:
                stack.append(c)      # opener: push it and wait
        return not stack             # leftovers never got closed
