class Node:
    def __init__(self, key):
        self.key = key
        self.left = None
        self.right = None


class BinarySearchTree:
    def __init__(self):
        self.root = None

    def insert(self, key):
        print(f"[INSERT] {key}")
        self.root = self._insert(self.root, key)

    def _insert(self, node, key):
        if node is None:
            print(f"  create node {key}")
            return Node(key)
        if key < node.key:
            print(f"  {key} < {node.key} -> go left")
            node.left = self._insert(node.left, key)
        elif key > node.key:
            print(f"  {key} > {node.key} -> go right")
            node.right = self._insert(node.right, key)
        else:
            print(f"  key {key} already present")
        return node

    def delete(self, key):
        print(f"[DELETE] {key}")
        self.root = self._delete(self.root, key)

    def _delete(self, node, key):
        if node is None:
            print("  key not found")
            return None

        if key < node.key:
            print(f"  {key} < {node.key} -> go left")
            node.left = self._delete(node.left, key)
            return node

        if key > node.key:
            print(f"  {key} > {node.key} -> go right")
            node.right = self._delete(node.right, key)
            return node

        print(f"  found node {node.key}")

        if node.left is None:
            return node.right
        if node.right is None:
            return node.left

        successor = self._min_value_node(node.right)
        print(f"  node has two children -> replace with inorder successor {successor.key}")
        node.key = successor.key
        node.right = self._delete(node.right, successor.key)
        return node

    def _min_value_node(self, node):
        current = node
        while current.left is not None:
            current = current.left
        return current

    def inorder(self):
        out = []
        self._inorder(self.root, out)
        return out

    def _inorder(self, node, out):
        if node is None:
            return
        self._inorder(node.left, out)
        out.append(node.key)
        self._inorder(node.right, out)

    def print_inorder(self):
        print("Inorder:", self.inorder())

    def print_tree(self):
        print("Binary Search Tree Structure")
        self._print_tree(self.root, 0, "Root")

    def _print_tree(self, node, level, branch):
        indent = "    " * level
        if node is None:
            print(f"{indent}{branch}: null")
            return

        print(f"{indent}{branch}: {node.key}")
        self._print_tree(node.left, level + 1, "L")
        self._print_tree(node.right, level + 1, "R")


if __name__ == "__main__":
    bst = BinarySearchTree()
    data = [50, 30, 70, 20, 40, 60, 80]

    for value in data:
        bst.insert(value)
    print("After inserts")
    bst.print_tree()

    bst.delete(20)
    bst.delete(30)
    bst.delete(50)

    print("Final tree")
    bst.print_tree()
