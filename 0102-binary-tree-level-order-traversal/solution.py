from collections import deque

# TreeNode is provided by LeetCode: val, left, right
class Solution:
    def levelOrder(self, root):
        res = []
        if root is None:
            return res
        q = deque([root])
        while q:
            # freeze the size: these are exactly the nodes of the current level
            size = len(q)
            level = []
            for _ in range(size):
                node = q.popleft()
                level.append(node.val)
                # children go to the back, so they form the next level
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            res.append(level)
        return res
