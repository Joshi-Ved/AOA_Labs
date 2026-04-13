import java.util.*;

public class Btreep {
    private final int m; // The order of the tree
    private Node root;

    public Btreep(int m) {
        this.m = m;
        this.root = new LeafNode();
    }

    private abstract class Node {
        List<Integer> keys = new ArrayList<>();
        abstract boolean isOverflow();
    }

    private class InternalNode extends Node {
        List<Node> children = new ArrayList<>();

        boolean isOverflow() { return keys.size() >= m; }
    }

    private class LeafNode extends Node {
        LeafNode next;

        boolean isOverflow() { return keys.size() >= m; }
    }

    // --- INSERT LOGIC ---
    public void insert(int key) {
        System.out.println("\n[INSERT] " + key);
        root = insert(root, key, true);
        if (root.isOverflow()) {
            System.out.println("Root overflow detected -> splitting root");
            root = splitRoot(true);
        }
        System.out.println("Tree snapshot after inserting " + key + ":");
        print();
    }

    private Node insert(Node node, int key, boolean trace) {
        if (node instanceof LeafNode) {
            LeafNode leaf = (LeafNode) node;
            int idx = Collections.binarySearch(leaf.keys, key);
            int insertIdx = idx < 0 ? -(idx + 1) : idx;
            leaf.keys.add(insertIdx, key);
            if (trace) {
                System.out.println("  Reached leaf " + leaf.keys + " -> inserted at position " + insertIdx);
            }
        } else {
            InternalNode internal = (InternalNode) node;
            int idx = findChildIndex(internal, key);
            if (trace) {
                System.out.println("  At internal " + internal.keys + " -> move to child " + idx);
            }
            Node child = internal.children.get(idx);
            insert(child, key, trace);

            if (child.isOverflow()) {
                if (trace) {
                    System.out.println("  Child overflow at parent " + internal.keys + " -> splitting child " + idx);
                }
                splitChild(internal, idx, trace);
            }
        }
        return node;
    }

    private int findChildIndex(InternalNode node, int key) {
        int idx = Collections.binarySearch(node.keys, key);
        return idx < 0 ? -(idx + 1) : idx + 1;
    }

    private void splitChild(InternalNode parent, int childIdx, boolean trace) {
        Node child = parent.children.get(childIdx);
        int mid = child.keys.size() / 2;

        if (child instanceof LeafNode) {
            LeafNode left = (LeafNode) child;
            LeafNode right = new LeafNode();
            
            // Move half the keys to the new leaf
            right.keys.addAll(left.keys.subList(mid, left.keys.size()));
            left.keys.subList(mid, left.keys.size()).clear();

            right.next = left.next;
            left.next = right;

            parent.keys.add(childIdx, right.keys.get(0));
            parent.children.add(childIdx + 1, right);
            if (trace) {
                System.out.println("    Leaf split -> left=" + left.keys + ", right=" + right.keys + ", promoted=" + right.keys.get(0));
            }
        } else {
            InternalNode left = (InternalNode) child;
            InternalNode right = new InternalNode();
            
            int upKey = left.keys.get(mid);
            
            right.keys.addAll(left.keys.subList(mid + 1, left.keys.size()));
            right.children.addAll(left.children.subList(mid + 1, left.children.size()));
            
            left.keys.subList(mid, left.keys.size()).clear();
            left.children.subList(mid + 1, left.children.size()).clear();

            parent.keys.add(childIdx, upKey);
            parent.children.add(childIdx + 1, right);
            if (trace) {
                System.out.println("    Internal split -> left=" + left.keys + ", right=" + right.keys + ", promoted=" + upKey);
            }
        }
    }

    private Node splitRoot(boolean trace) {
        InternalNode newRoot = new InternalNode();
        newRoot.children.add(root);
        splitChild(newRoot, 0, trace);
        return newRoot;
    }

    public boolean delete(int key) {
        System.out.println("\n[DELETE] " + key);
        List<Integer> allKeys = getAllKeys();
        boolean removed = allKeys.remove(Integer.valueOf(key));

        if (!removed) {
            System.out.println("Final Result: key " + key + " not found");
            return false;
        }

        root = new LeafNode();
        for (int value : allKeys) {
            root = insert(root, value, false);
            if (root.isOverflow()) {
                root = splitRoot(false);
            }
        }

        System.out.println("Final Result: key " + key + " deleted");
        print();
        return true;
    }

    public List<Integer> getAllKeys() {
        List<Integer> keys = new ArrayList<>();
        LeafNode leaf = getLeftmostLeaf();
        while (leaf != null) {
            keys.addAll(leaf.keys);
            leaf = leaf.next;
        }
        return keys;
    }

    private LeafNode getLeftmostLeaf() {
        Node current = root;
        while (current instanceof InternalNode) {
            current = ((InternalNode) current).children.get(0);
        }
        return (LeafNode) current;
    }

    // --- PRINTING LOGIC (Tree Fashion) ---
    public void print() {
        System.out.println("B+ Tree Structure");
        print(root, 0);
    }

    private void print(Node node, int level) {
        String indent = "    ".repeat(level);
        if (node instanceof LeafNode) {
            System.out.println(indent + "Leaf: " + node.keys);
        } else {
            System.out.println(indent + "Internal: " + node.keys);
            for (Node child : ((InternalNode) node).children) {
                print(child, level + 1);
            }
        }
    }

    // --- SEARCH LOGIC ---
    public boolean search(int key) {
        System.out.println("\n[SEARCH] " + key);
        Node current = root;
        int level = 0;

        while (current instanceof InternalNode) {
            InternalNode internal = (InternalNode) current;
            int idx = findChildIndex(internal, key);
            System.out.println("  Level " + level + " internal " + internal.keys + " -> choose child " + idx);
            current = internal.children.get(idx);
            level++;
        }

        LeafNode leaf = (LeafNode) current;
        int pos = Collections.binarySearch(leaf.keys, key);
        System.out.println("  Reached leaf " + leaf.keys);

        if (pos >= 0) {
            System.out.println("Final Result: key " + key + " found in leaf at position " + pos);
            return true;
        }

        System.out.println("Final Result: key " + key + " not found");
        return false;
    }

    // --- MAIN METHOD ---
    public static void main(String[] args) {
        Btreep tree = new Btreep(3); // Order 3
        int[] data = {1, 4, 7, 10, 17, 21, 31, 25, 19, 20};

        System.out.println("Inserting: 1, 4, 7, 10, 17, 21, 31, 25, 19, 20\n");
        for (int x : data) {
            tree.insert(x);
        }

        System.out.println("\nFinal Tree:");
        tree.print();

        tree.search(19);
        tree.search(18);

        tree.delete(21);
        tree.delete(7);
        tree.delete(99);

        System.out.println("Final Tree:");
        tree.print();
    }
}