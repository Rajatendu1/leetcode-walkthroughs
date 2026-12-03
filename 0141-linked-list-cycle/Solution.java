// LeetCode 141 - Linked List Cycle (Easy)
// ListNode is provided by LeetCode: int val, ListNode next
public class Solution {
    public boolean hasCycle(ListNode head) {
        // tortoise moves one node per tick, hare moves two
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // inside a loop the hare gains one position per tick,
            // so it can never skip past the tortoise forever
            if (slow == fast) return true;
        }
        // the hare reached the end: the track is straight
        return false;
    }
}
