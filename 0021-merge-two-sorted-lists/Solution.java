// LeetCode 21 - Merge Two Sorted Lists (Easy)
// ListNode is provided by LeetCode: int val, ListNode next
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // a dummy knot makes the first stitch as easy as the rest
        ListNode dummy = new ListNode(0), tail = dummy;
        while (list1 != null && list2 != null) {
            // stitch whichever pinned tag is smaller, then slide its pin
            if (list1.val <= list2.val) { tail.next = list1; list1 = list1.next; }
            else                        { tail.next = list2; list2 = list2.next; }
            tail = tail.next;
        }
        // one ribbon ran out: attach the other's remainder as-is (already sorted)
        tail.next = list1 != null ? list1 : list2;
        return dummy.next;
    }
}
