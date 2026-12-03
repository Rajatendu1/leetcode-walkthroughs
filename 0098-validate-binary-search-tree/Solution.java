// TreeNode is provided by LeetCode: int val, TreeNode left, TreeNode right
class Solution {
    public boolean isValidBST(TreeNode root) { return ok(root, null, null); }
    // every node must stay strictly between a lower and an upper bound
    // that come from ALL its ancestors, not just its parent
    private boolean ok(TreeNode node, Integer lo, Integer hi) {
        if (node == null) return true;
        if ((lo != null && node.val <= lo) || (hi != null && node.val >= hi)) return false;
        // going left: this node becomes the new upper bound
        // going right: this node becomes the new lower bound
        return ok(node.left, lo, node.val) && ok(node.right, node.val, hi);
    }
}
