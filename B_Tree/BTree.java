import java.util.ArrayList;
import java.util.List;

public class BTree {
    static class BTreeNode {
        int t;
        List<Integer> keys;
        List<BTreeNode> children;
        boolean leaf;

        BTreeNode(int t, boolean leaf) {
            this.t = t;
            this.leaf = leaf;
            this.keys = new ArrayList<>();
            this.children = new ArrayList<>();
        }

        void traverse(List<Integer> out) {
            int i;
            for (i = 0; i < keys.size(); i++) {
                if (!leaf) {
                    children.get(i).traverse(out);
                }
                out.add(keys.get(i));
            }
            if (!leaf) {
                children.get(i).traverse(out);
            }
        }

        int findKey(int key) {
            int idx = 0;
            while (idx < keys.size() && keys.get(idx) < key) {
                idx++;
            }
            return idx;
        }

        void splitChild(int i) {
            BTreeNode y = children.get(i);
            BTreeNode z = new BTreeNode(y.t, y.leaf);

            int median = y.keys.get(t - 1);

            for (int j = t; j < y.keys.size(); j++) {
                z.keys.add(y.keys.get(j));
            }

            while (y.keys.size() > t - 1) {
                y.keys.remove(y.keys.size() - 1);
            }

            if (!y.leaf) {
                for (int j = t; j < y.children.size(); j++) {
                    z.children.add(y.children.get(j));
                }
                while (y.children.size() > t) {
                    y.children.remove(y.children.size() - 1);
                }
            }

            children.add(i + 1, z);
            keys.add(i, median);
        }

        void insertNonFull(int key) {
            int i = keys.size() - 1;

            if (leaf) {
                keys.add(0);
                while (i >= 0 && key < keys.get(i)) {
                    keys.set(i + 1, keys.get(i));
                    i--;
                }
                keys.set(i + 1, key);
                return;
            }

            while (i >= 0 && key < keys.get(i)) {
                i--;
            }
            i++;

            if (children.get(i).keys.size() == 2 * t - 1) {
                splitChild(i);
                if (key > keys.get(i)) {
                    i++;
                }
            }

            children.get(i).insertNonFull(key);
        }

        void remove(int key) {
            int idx = findKey(key);

            if (idx < keys.size() && keys.get(idx) == key) {
                if (leaf) {
                    removeFromLeaf(idx);
                } else {
                    removeFromNonLeaf(idx);
                }
                return;
            }

            if (leaf) {
                return;
            }

            boolean flag = idx == keys.size();

            if (children.get(idx).keys.size() < t) {
                fill(idx);
            }

            if (flag && idx > keys.size()) {
                children.get(idx - 1).remove(key);
            } else {
                children.get(idx).remove(key);
            }
        }

        void removeFromLeaf(int idx) {
            keys.remove(idx);
        }

        void removeFromNonLeaf(int idx) {
            int key = keys.get(idx);

            if (children.get(idx).keys.size() >= t) {
                int pred = getPred(idx);
                keys.set(idx, pred);
                children.get(idx).remove(pred);
            } else if (children.get(idx + 1).keys.size() >= t) {
                int succ = getSucc(idx);
                keys.set(idx, succ);
                children.get(idx + 1).remove(succ);
            } else {
                merge(idx);
                children.get(idx).remove(key);
            }
        }

        int getPred(int idx) {
            BTreeNode cur = children.get(idx);
            while (!cur.leaf) {
                cur = cur.children.get(cur.keys.size());
            }
            return cur.keys.get(cur.keys.size() - 1);
        }

        int getSucc(int idx) {
            BTreeNode cur = children.get(idx + 1);
            while (!cur.leaf) {
                cur = cur.children.get(0);
            }
            return cur.keys.get(0);
        }

        void fill(int idx) {
            if (idx != 0 && children.get(idx - 1).keys.size() >= t) {
                borrowFromPrev(idx);
            } else if (idx != keys.size() && children.get(idx + 1).keys.size() >= t) {
                borrowFromNext(idx);
            } else {
                if (idx != keys.size()) {
                    merge(idx);
                } else {
                    merge(idx - 1);
                }
            }
        }

        void borrowFromPrev(int idx) {
            BTreeNode child = children.get(idx);
            BTreeNode sibling = children.get(idx - 1);

            child.keys.add(0, keys.get(idx - 1));

            if (!child.leaf) {
                child.children.add(0, sibling.children.remove(sibling.children.size() - 1));
            }

            keys.set(idx - 1, sibling.keys.remove(sibling.keys.size() - 1));
        }

        void borrowFromNext(int idx) {
            BTreeNode child = children.get(idx);
            BTreeNode sibling = children.get(idx + 1);

            child.keys.add(keys.get(idx));

            if (!child.leaf) {
                child.children.add(sibling.children.remove(0));
            }

            keys.set(idx, sibling.keys.remove(0));
        }

        void merge(int idx) {
            BTreeNode child = children.get(idx);
            BTreeNode sibling = children.get(idx + 1);

            child.keys.add(keys.remove(idx));
            child.keys.addAll(sibling.keys);

            if (!child.leaf) {
                child.children.addAll(sibling.children);
            }

            children.remove(idx + 1);
        }
    }

    private BTreeNode root;
    private final int t;

    public BTree(int t) {
        this.t = t;
        this.root = null;
    }

    public void insert(int key) {
        System.out.println("[INSERT] " + key);

        if (root == null) {
            root = new BTreeNode(t, true);
            root.keys.add(key);
            return;
        }

        if (root.keys.size() == 2 * t - 1) {
            BTreeNode s = new BTreeNode(t, false);
            s.children.add(root);
            s.splitChild(0);

            int i = 0;
            if (s.keys.get(0) < key) {
                i++;
            }
            s.children.get(i).insertNonFull(key);
            root = s;
        } else {
            root.insertNonFull(key);
        }
    }

    public void remove(int key) {
        System.out.println("[DELETE] " + key);

        if (root == null) {
            return;
        }

        root.remove(key);

        if (root.keys.size() == 0) {
            if (root.leaf) {
                root = null;
            } else {
                root = root.children.get(0);
            }
        }
    }

    public List<Integer> traverse() {
        List<Integer> out = new ArrayList<>();
        if (root != null) {
            root.traverse(out);
        }
        return out;
    }

    public void printTree() {
        System.out.println("B-Tree Structure");
        if (root == null) {
            System.out.println("Root: null");
            return;
        }
        printNode(root, 0, "Root");
    }

    private void printNode(BTreeNode node, int level, String label) {
        String indent = "    ".repeat(level);
        System.out.println(indent + label + ": " + node.keys);
        if (node.leaf) {
            return;
        }
        for (int i = 0; i < node.children.size(); i++) {
            printNode(node.children.get(i), level + 1, "Child " + i);
        }
    }

    public static void main(String[] args) {
        BTree tree = new BTree(3);

        int[] values = {10, 20, 5, 6, 12, 30, 7, 17};
        for (int value : values) {
            tree.insert(value);
        }

        System.out.println("After inserts");
        tree.printTree();

        int[] deletions = {6, 13, 7, 4, 2, 16};
        for (int key : deletions) {
            tree.remove(key);
            System.out.println("After deleting " + key);
            tree.printTree();
        }
    }
}
