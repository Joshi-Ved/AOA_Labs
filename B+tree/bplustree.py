import bisect


class BPlusTree:
    class Node:
        def __init__(self):
            self.keys = []

        def is_overflow(self, order):
            return len(self.keys) >= order

    class InternalNode(Node):
        def __init__(self):
            super().__init__()
            self.children = []

    class LeafNode(Node):
        def __init__(self):
            super().__init__()
            self.next = None

    def __init__(self, order):
        self.order = order
        self.root = self.LeafNode()

    def insert(self, key):
        print(f"[INSERT] {key}")
        self._insert(self.root, key)
        if self.root.is_overflow(self.order):
            print("  root overflow -> split root")
            self.root = self._split_root()
        self.print_tree()

    def _insert(self, node, key):
        if isinstance(node, self.LeafNode):
            idx = bisect.bisect_left(node.keys, key)
            node.keys.insert(idx, key)
            print(f"  reached leaf {node.keys} -> inserted at {idx}")
            return

        idx = self._find_child_index(node, key)
        print(f"  at internal {node.keys} -> move child {idx}")
        child = node.children[idx]
        self._insert(child, key)

        if child.is_overflow(self.order):
            print(f"  child overflow at index {idx} -> split")
            self._split_child(node, idx)

    def _find_child_index(self, node, key):
        idx = bisect.bisect_left(node.keys, key)
        if idx < len(node.keys) and node.keys[idx] == key:
            return idx + 1
        return idx

    def _split_child(self, parent, child_idx):
        child = parent.children[child_idx]
        mid = len(child.keys) // 2

        if isinstance(child, self.LeafNode):
            left = child
            right = self.LeafNode()

            right.keys = left.keys[mid:]
            left.keys = left.keys[:mid]

            right.next = left.next
            left.next = right

            parent.keys.insert(child_idx, right.keys[0])
            parent.children.insert(child_idx + 1, right)
            print(f"    leaf split -> left={left.keys}, right={right.keys}, promoted={right.keys[0]}")
            return

        left = child
        right = self.InternalNode()

        up_key = left.keys[mid]
        right.keys = left.keys[mid + 1 :]
        right.children = left.children[mid + 1 :]

        left.keys = left.keys[:mid]
        left.children = left.children[: mid + 1]

        parent.keys.insert(child_idx, up_key)
        parent.children.insert(child_idx + 1, right)
        print(f"    internal split -> left={left.keys}, right={right.keys}, promoted={up_key}")

    def _split_root(self):
        new_root = self.InternalNode()
        new_root.children.append(self.root)
        self._split_child(new_root, 0)
        return new_root

    def search(self, key):
        print(f"[SEARCH] {key}")
        current = self.root
        level = 0

        while isinstance(current, self.InternalNode):
            idx = self._find_child_index(current, key)
            print(f"  level {level} internal {current.keys} -> child {idx}")
            current = current.children[idx]
            level += 1

        pos = bisect.bisect_left(current.keys, key)
        if pos < len(current.keys) and current.keys[pos] == key:
            print(f"Final Result: key {key} found")
            return True

        print(f"Final Result: key {key} not found")
        return False

    def delete(self, key):
        print(f"[DELETE] {key}")
        all_keys = self.get_all_keys()
        try:
            all_keys.remove(key)
        except ValueError:
            print("  key not found")
            return False

        self.root = self.LeafNode()
        for value in all_keys:
            self._insert(self.root, value)
            if self.root.is_overflow(self.order):
                self.root = self._split_root()

        print(f"  deleted {key} and rebuilt tree")
        self.print_tree()
        return True

    def get_all_keys(self):
        out = []
        leaf = self._leftmost_leaf()
        while leaf is not None:
            out.extend(leaf.keys)
            leaf = leaf.next
        return out

    def _leftmost_leaf(self):
        current = self.root
        while isinstance(current, self.InternalNode):
            current = current.children[0]
        return current

    def print_tree(self):
        print("B+ Tree Structure")
        self._print(self.root, 0)

    def _print(self, node, level):
        indent = "    " * level
        if isinstance(node, self.LeafNode):
            print(f"{indent}Leaf: {node.keys}")
            return

        print(f"{indent}Internal: {node.keys}")
        for child in node.children:
            self._print(child, level + 1)


if __name__ == "__main__":
    tree = BPlusTree(3)
    data = [1, 4, 7, 10, 17, 21, 31, 25, 19, 20]

    for value in data:
        tree.insert(value)

    tree.search(19)
    tree.search(18)

    tree.delete(21)
    tree.delete(7)
    tree.delete(99)

    print("Final tree")
    tree.print_tree()
