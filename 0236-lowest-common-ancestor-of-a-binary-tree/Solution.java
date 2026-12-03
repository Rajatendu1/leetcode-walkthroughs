// TreeNode is provided by LeetCode: int val, TreeNode left, TreeNode right
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // if we hit null, p or q, report it upward
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        // one target on each side: this node is where the paths split
        if (left != null && right != null) return root;
        // otherwise pass up whichever side found something
        return left != null ? left : right;
    }
}
