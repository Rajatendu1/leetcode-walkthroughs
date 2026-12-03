# LeetCode 206 - Reverse Linked List (Easy)
# ListNode is provided by LeetCode: val, next
class Solution:
    def reverseList(self, head):
        # three fingers on the strip: previous, current, next
        prev, curr = None, head
        while curr:
            # save next, flip the arrow, slide both forward in one line
            curr.next, prev, curr = prev, curr, curr.next
        # previous now sits on the old tail: the new head
        return prev
