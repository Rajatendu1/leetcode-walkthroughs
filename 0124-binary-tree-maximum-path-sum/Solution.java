// TreeNode is provided by LeetCode: int val, TreeNode left, TreeNode right
class Solution {
    private int best;
    public int maxPathSum(TreeNode root) {
        best = Integer.MIN_VALUE;
        gain(root);
        return best;
    }
    private int gain(TreeNode node) {
        if (node == null) return 0;
        // a negative branch only hurts, so take it as 0 (skip it)
        int l = Math.max(gain(node.left), 0);
        int r = Math.max(gain(node.right), 0);
        // best path that bends at this node uses both branches
        best = Math.max(best, node.val + l + r);
        // but the parent can only extend ONE branch downward
        return node.val + Math.max(l, r);
    }
}
