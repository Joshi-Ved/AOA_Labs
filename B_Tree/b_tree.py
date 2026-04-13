class BTreeNode:
    def __init__(self, t, leaf):
        self.t = t
        self.leaf = leaf
        self.keys = []
        self.children = []

    def traverse(self, out):
        for i in range(len(self.keys)):
            if not self.leaf:
                self.children[i].traverse(out)
            out.append(self.keys[i])
        if not self.leaf:
            self.children[len(self.keys)].traverse(out)

    def search(self, key):
        i = 0
        while i < len(self.keys) and key > self.keys[i]:
            i += 1
        if i < len(self.keys) and self.keys[i] == key:
            return self
        if self.leaf:
            return None
        return self.children[i].search(key)

    def split_child(self, i):
        t = self.t
        y = self.children[i]
        z = BTreeNode(t, y.leaf)

        median = y.keys[t - 1]
        z.keys = y.keys[t:]
        y.keys = y.keys[: t - 1]

        if not y.leaf:
            z.children = y.children[t:]
            y.children = y.children[:t]

        self.children.insert(i + 1, z)
        self.keys.insert(i, median)

    def insert_non_full(self, key):
        i = len(self.keys) - 1

        if self.leaf:
            self.keys.append(0)
            while i >= 0 and key < self.keys[i]:
                self.keys[i + 1] = self.keys[i]
                i -= 1
            self.keys[i + 1] = key
            return

        while i >= 0 and key < self.keys[i]:
            i -= 1
        i += 1

        if len(self.children[i].keys) == 2 * self.t - 1:
            self.split_child(i)
            if key > self.keys[i]:
                i += 1

        self.children[i].insert_non_full(key)

    def find_key(self, key):
        idx = 0
        while idx < len(self.keys) and self.keys[idx] < key:
            idx += 1
        return idx

    def remove(self, key):
        idx = self.find_key(key)

        if idx < len(self.keys) and self.keys[idx] == key:
            if self.leaf:
                self.remove_from_leaf(idx)
            else:
                self.remove_from_non_leaf(idx)
            return

        if self.leaf:
            return

        flag = idx == len(self.keys)

        if len(self.children[idx].keys) < self.t:
            self.fill(idx)

        if flag and idx > len(self.keys):
            self.children[idx - 1].remove(key)
        else:
            self.children[idx].remove(key)

    def remove_from_leaf(self, idx):
        self.keys.pop(idx)

    def remove_from_non_leaf(self, idx):
        key = self.keys[idx]

        if len(self.children[idx].keys) >= self.t:
            pred = self.get_pred(idx)
            self.keys[idx] = pred
            self.children[idx].remove(pred)
        elif len(self.children[idx + 1].keys) >= self.t:
            succ = self.get_succ(idx)
            self.keys[idx] = succ
            self.children[idx + 1].remove(succ)
        else:
            self.merge(idx)
            self.children[idx].remove(key)

    def get_pred(self, idx):
        cur = self.children[idx]
        while not cur.leaf:
            cur = cur.children[len(cur.keys)]
        return cur.keys[-1]

    def get_succ(self, idx):
        cur = self.children[idx + 1]
        while not cur.leaf:
            cur = cur.children[0]
        return cur.keys[0]

    def fill(self, idx):
        if idx != 0 and len(self.children[idx - 1].keys) >= self.t:
            self.borrow_from_prev(idx)
        elif idx != len(self.keys) and len(self.children[idx + 1].keys) >= self.t:
            self.borrow_from_next(idx)
        else:
            if idx != len(self.keys):
                self.merge(idx)
            else:
                self.merge(idx - 1)

    def borrow_from_prev(self, idx):
        child = self.children[idx]
        sibling = self.children[idx - 1]

        child.keys.insert(0, self.keys[idx - 1])

        if not child.leaf:
            child.children.insert(0, sibling.children.pop())

        self.keys[idx - 1] = sibling.keys.pop()

    def borrow_from_next(self, idx):
        child = self.children[idx]
        sibling = self.children[idx + 1]

        child.keys.append(self.keys[idx])

        if not child.leaf:
            child.children.append(sibling.children.pop(0))

        self.keys[idx] = sibling.keys.pop(0)

    def merge(self, idx):
        child = self.children[idx]
        sibling = self.children[idx + 1]

        child.keys.append(self.keys[idx])
        child.keys.extend(sibling.keys)

        if not child.leaf:
            child.children.extend(sibling.children)

        self.keys.pop(idx)
        self.children.pop(idx + 1)


class BTree:
    def __init__(self, t):
        self.root = None
        self.t = t

    def insert(self, key):
        print(f"[INSERT] {key}")
        if self.root is None:
            self.root = BTreeNode(self.t, True)
            self.root.keys.append(key)
            return

        if len(self.root.keys) == 2 * self.t - 1:
            new_root = BTreeNode(self.t, False)
            new_root.children.append(self.root)
            new_root.split_child(0)

            i = 0
            if key > new_root.keys[0]:
                i += 1
            new_root.children[i].insert_non_full(key)
            self.root = new_root
        else:
            self.root.insert_non_full(key)

    def remove(self, key):
        print(f"[DELETE] {key}")
        if self.root is None:
            return

        self.root.remove(key)

        if len(self.root.keys) == 0:
            if self.root.leaf:
                self.root = None
            else:
                self.root = self.root.children[0]

    def traverse(self):
        out = []
        if self.root is not None:
            self.root.traverse(out)
        return out

    def print_tree(self):
        print("B-Tree Structure")
        if self.root is None:
            print("Root: null")
            return
        self._print_node(self.root, 0, "Root")

    def _print_node(self, node, level, label):
        indent = "    " * level
        print(f"{indent}{label}: {node.keys}")
        if node.leaf:
            return
        for index, child in enumerate(node.children):
            self._print_node(child, level + 1, f"Child {index}")


if __name__ == "__main__":
    tree = BTree(3)
    for value in [10, 20, 5, 6, 12, 30, 7, 17]:
        tree.insert(value)

    print("After inserts")
    tree.print_tree()

    for key in [6, 13, 7, 4, 2, 16]:
        tree.remove(key)
        print(f"After deleting {key}")
        tree.print_tree()
