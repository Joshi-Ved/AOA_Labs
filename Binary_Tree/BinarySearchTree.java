import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    static class Node {
        int key;
        Node left;
        Node right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int key) {
        System.out.println("[INSERT] " + key);
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        if (node == null) {
            System.out.println("  create node " + key);
            return new Node(key);
        }

        if (key < node.key) {
            System.out.println("  " + key + " < " + node.key + " -> go left");
            node.left = insert(node.left, key);
        } else if (key > node.key) {
            System.out.println("  " + key + " > " + node.key + " -> go right");
            node.right = insert(node.right, key);
        } else {
            System.out.println("  key " + key + " already present");
        }

        return node;
    }

    public void delete(int key) {
        System.out.println("[DELETE] " + key);
        root = delete(root, key);
    }

    private Node delete(Node node, int key) {
        if (node == null) {
            System.out.println("  key not found");
            return null;
        }

        if (key < node.key) {
            System.out.println("  " + key + " < " + node.key + " -> go left");
            node.left = delete(node.left, key);
            return node;
        }

        if (key > node.key) {
            System.out.println("  " + key + " > " + node.key + " -> go right");
            node.right = delete(node.right, key);
            return node;
        }

        System.out.println("  found node " + node.key);

        if (node.left == null) {
            return node.right;
        }

        if (node.right == null) {
            return node.left;
        }

        Node successor = minValueNode(node.right);
        System.out.println("  node has two children -> replace with inorder successor " + successor.key);
        node.key = successor.key;
        node.right = delete(node.right, successor.key);
        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public List<Integer> inorder() {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }

    private void inorder(Node node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.key);
        inorder(node.right, result);
    }

    public void printInorder() {
        System.out.println("Inorder: " + inorder());
    }

    public void printTree() {
        System.out.println("Binary Search Tree Structure");
        printTree(root, 0, "Root");
    }

    private void printTree(Node node, int level, String branch) {
        String indent = "    ".repeat(level);
        if (node == null) {
            System.out.println(indent + branch + ": null");
            return;
        }

        System.out.println(indent + branch + ": " + node.key);
        printTree(node.left, level + 1, "L");
        printTree(node.right, level + 1, "R");
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        int[] data = {50, 30, 70, 20, 40, 60, 80};

        for (int value : data) {
            bst.insert(value);
        }

        System.out.println("After inserts");
        bst.printTree();

        bst.delete(20);
        bst.delete(30);
        bst.delete(50);

        System.out.println("Final tree");
        bst.printTree();
    }
}
