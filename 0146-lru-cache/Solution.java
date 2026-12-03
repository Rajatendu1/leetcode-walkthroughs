import java.util.*;

class LRUCache {
    private static class Node {
        int key, val;
        Node prev, next;
        Node(int k, int v) { key = k; val = v; }
    }

    private final int cap;
    private final Map<Integer, Node> map = new HashMap<>(); // key -> node
    private final Node head = new Node(0, 0), tail = new Node(0, 0); // fake ends

    public LRUCache(int capacity) {
        cap = capacity;
        head.next = tail;
        tail.prev = head;
    }

    private void remove(Node n) {              // unhook in O(1)
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void addFront(Node n) {            // hook right after head
        n.next = head.next;
        n.prev = head;
        head.next.prev = n;
        head.next = n;
    }

    public int get(int key) {
        Node n = map.get(key);
        if (n == null) return -1;
        remove(n);                             // used now: move to front
        addFront(n);
        return n.val;
    }

    public void put(int key, int value) {
        Node old = map.get(key);
        if (old != null) remove(old);
        Node n = new Node(key, value);
        map.put(key, n);
        addFront(n);
        if (map.size() > cap) {
            Node oldest = tail.prev;           // least recently used
            remove(oldest);
            map.remove(oldest.key);
        }
    }
}
