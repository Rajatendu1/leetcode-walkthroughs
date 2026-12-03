# LeetCode 23 - Merge k Sorted Lists (Hard)
# ListNode is provided by LeetCode: val, next
import heapq

class Solution:
    def mergeKLists(self, lists):
        # the podium: a min-heap of (value, tie-breaker, node);
        # the tie-breaker keeps nodes from being compared to each other
        podium = []
        for i, node in enumerate(lists):
            if node:
                heapq.heappush(podium, (node.val, i, node))
        dummy = tail = ListNode()
        serial = len(lists)  # fresh tie-breakers for later pushes
        while podium:
            # the smallest tag plays next and goes onto the leaderboard
            _, _, winner = heapq.heappop(podium)
            tail.next = winner
            tail = tail.next
            # its belt sends the next tag up to the podium
            if winner.next:
                heapq.heappush(podium, (winner.next.val, serial, winner.next))
                serial += 1
        return dummy.next
