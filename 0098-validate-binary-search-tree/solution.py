# TreeNode is provided by LeetCode: val, left, right
class Solution:
    def isValidBST(self, root):
        # every node must stay strictly between a lower and an upper bound
        # that come from ALL its ancestors, not just its parent
        def ok(node, lo, hi):
            if node is None:
                return True
            if (lo is not None and node.val <= lo) or (hi is not None and node.val >= hi):
                return False
            # going left: this node becomes the new upper bound
            # going right: this node becomes the new lower bound
            return ok(node.left, lo, node.val) and ok(node.right, node.val, hi)
        return ok(root, None, None)
