// LeetCode 23 - Merge k Sorted Lists (Hard)
// ListNode is provided by LeetCode: int val, ListNode next
import java.util.PriorityQueue;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        // the podium: a min-heap that always lifts the smallest current tag
        PriorityQueue<ListNode> podium = new PriorityQueue<>((a, b) -> a.val - b.val);
        // seed it with the head of every non-empty belt
        for (ListNode node : lists) {
            if (node != null) podium.offer(node);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!podium.isEmpty()) {
            // the smallest tag plays next and goes onto the leaderboard
            ListNode winner = podium.poll();
            tail.next = winner;
            tail = tail.next;
            // its belt sends the next tag up to the podium
            if (winner.next != null) podium.offer(winner.next);
        }
        return dummy.next;
    }
}
