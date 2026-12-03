# TreeNode is provided by LeetCode: val, left, right
class Solution:
    def lowestCommonAncestor(self, root, p, q):
        # if we hit None, p or q, report it upward
        if root is None or root is p or root is q:
            return root
        left = self.lowestCommonAncestor(root.left, p, q)
        right = self.lowestCommonAncestor(root.right, p, q)
        # one target on each side: this node is where the paths split
        if left and right:
            return root
        # otherwise pass up whichever side found something
        return left if left else right
