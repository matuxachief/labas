package labs.labs9;

import java.util.Scanner;

public class Main1 {
    static class Node {
        int key;
        Node left, right;

        public Node(int key) {
            this.key = key;
        }
    }

    static Node root = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNext()) {
            String command = scanner.next();
            int x = scanner.nextInt();

            switch (command) {
                case "insert":
                    insert(x);
                    break;
                case "delete":
                    delete(x);
                    break;
                case "has":
                    System.out.println(contains(x) ? "t" : "f");
                    break;
                case "next":
                    System.out.println(findNext(x));
                    break;
                case "prev":
                    System.out.println(findPrev(x));
                    break;
            }
        }
        scanner.close();
    }

    static void insert(int x) {
        root = insertRec(root, x);
    }

    static Node insertRec(Node node, int x) {
        if (node == null) return new Node(x);
        if (x < node.key) {
            node.left = insertRec(node.left, x);
        } else if (x > node.key) {
            node.right = insertRec(node.right, x);
        }
        return node;
    }

    static void delete(int x) {
        root = deleteRec(root, x);
    }

    static Node deleteRec(Node node, int x) {
        if (node == null) return null;
        if (x < node.key) {
            node.left = deleteRec(node.left, x);
        } else if (x > node.key) {
            node.right = deleteRec(node.right, x);
        } else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            node.key = minValue(node.right);
            node.right = deleteRec(node.right, node.key);
        }
        return node;
    }

    static int minValue(Node node) {
        int min = node.key;
        while (node.left != null) {
            min = node.left.key;
            node = node.left;
        }
        return min;
    }

    static boolean contains(int x) {
        Node current = root;
        while (current != null) {
            if (x == current.key) return true;
            if (x < current.key) current = current.left;
            else current = current.right;
        }
        return false;
    }

    static int findNext(int x) {
        Node current = root;
        Integer ans = null;
        while (current != null) {
            if (current.key > x) {
                ans = current.key;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return ans;
    }

    static int findPrev(int x) {
        Node current = root;
        Integer ans = null;
        while (current != null) {
            if (current.key < x) {
                ans = current.key;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return ans;
    }
}