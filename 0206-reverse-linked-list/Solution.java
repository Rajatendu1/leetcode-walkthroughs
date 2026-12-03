// LeetCode 206 - Reverse Linked List (Easy)
// ListNode is provided by LeetCode: int val, ListNode next
class Solution {
    public ListNode reverseList(ListNode head) {
        // three fingers on the strip: previous, current, next
        ListNode prev = null, curr = head;
        while (curr != null) {
            ListNode next = curr.next; // remember what comes next
            curr.next = prev;          // flip this arrow backwards
            prev = curr;               // slide previous forward
            curr = next;               // slide current forward
        }
        // previous now sits on the old tail: the new head
        return prev;
    }
}
