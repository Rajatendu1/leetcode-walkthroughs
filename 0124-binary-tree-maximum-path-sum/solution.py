# TreeNode is provided by LeetCode: val, left, right
class Solution:
    def maxPathSum(self, root):
        best = [float('-inf')]
        def gain(node):
            if node is None:
                return 0
            # a negative branch only hurts, so take it as 0 (skip it)
            l = max(gain(node.left), 0)
            r = max(gain(node.right), 0)
            # best path that bends at this node uses both branches
            best[0] = max(best[0], node.val + l + r)
            # but the parent can only extend ONE branch downward
            return node.val + max(l, r)
        gain(root)
        return best[0]
