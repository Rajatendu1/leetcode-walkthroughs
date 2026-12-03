# TreeNode is provided by LeetCode: val, left, right
class Solution:
    def maxDepth(self, root):
        # an empty tree has depth 0
        if root is None:
            return 0
        # depth = 1 (this node) + the deeper of the two subtrees
        return 1 + max(self.maxDepth(root.left), self.maxDepth(root.right))
