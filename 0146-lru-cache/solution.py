class Node:
    def __init__(self, key=0, val=0):
        self.key, self.val = key, val
        self.prev = self.next = None

class LRUCache:
    def __init__(self, capacity):
        self.cap = capacity
        self.map = {}                        # key -> node
        self.head, self.tail = Node(), Node()  # fake ends
        self.head.next, self.tail.prev = self.tail, self.head

    def _remove(self, node):                 # unhook in O(1)
        node.prev.next, node.next.prev = node.next, node.prev

    def _add_front(self, node):              # hook right after head
        node.next, node.prev = self.head.next, self.head
        self.head.next.prev = node
        self.head.next = node

    def get(self, key):
        if key not in self.map:
            return -1
        node = self.map[key]
        self._remove(node)                   # used now: move to front
        self._add_front(node)
        return node.val

    def put(self, key, value):
        if key in self.map:
            self._remove(self.map[key])
        node = self.map[key] = Node(key, value)
        self._add_front(node)
        if len(self.map) > self.cap:
            oldest = self.tail.prev          # least recently used
            self._remove(oldest)
            del self.map[oldest.key]
