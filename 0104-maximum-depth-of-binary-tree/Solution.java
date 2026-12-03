// TreeNode is provided by LeetCode: int val, TreeNode left, TreeNode right
class Solution {
    public int maxDepth(TreeNode root) {
        // an empty tree has depth 0
        if (root == null) return 0;
        // depth = 1 (this node) + the deeper of the two subtrees
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
}
