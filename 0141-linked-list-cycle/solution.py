# LeetCode 141 - Linked List Cycle (Easy)
# ListNode is provided by LeetCode: val, next
class Solution:
    def hasCycle(self, head):
        # tortoise moves one node per tick, hare moves two
        slow = fast = head
        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next
            # inside a loop the hare gains one position per tick:
            # a meeting proves the cycle
            if slow is fast:
                return True
        # the hare reached the end: the track is straight
        return False
