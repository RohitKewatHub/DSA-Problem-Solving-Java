package AVL_Tree;
// import java.util.*;

public class AVLTree {

    // ---------- Node Structure ----------
    static class Node {
        int data, height;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.height = 1;
        }
    }

    static Node root;

    
 // ---------- Height ----------
    static int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    // ---------- Balance Factor ----------
    static int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right)   ;
    }

    // ---------- Right Rotation ----------
    static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    // ---------- Left Rotation ----------
    static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    // ---------- INSERT ----------
    static Node insert(Node root, int key) {
        if (root == null)
            return new Node(key);  

        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);
        else
            return root; // duplicates not allowed

        root.height = Math.max(height(root.left), height(root.right)) + 1;
        int bf = getBalance(root);

        // LL
        if (bf > 1 && key < root.left.data)
            return rightRotate(root);

        // RR
        if (bf < -1 && key > root.right.data)
            return leftRotate(root);

        // LR
        if (bf > 1 && key > root.left.data) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RL
        if (bf < -1 && key < root.right.data) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // ---------- MIN VALUE NODE ----------
    static Node getMin(Node root) {
        Node curr = root;
        while (curr.left != null)
            curr = curr.left;
        return curr;
    }

    // ---------- DELETE ----------
    static Node delete(Node root, int key) {

        if (root == null)
            return root;

        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            // one or zero child
            if (root.left == null || root.right == null) {
                Node temp = (root.left != null) ? root.left : root.right;
                if (temp == null)
                    root = null;
                else
                    root = temp;
            }
            // two children
            else {
                Node temp = getMin(root.right);
                root.data = temp.data;
                root.right = delete(root.right, temp.data);
            }
        }

        if (root == null)
            return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;
        int bf = getBalance(root);

        // LL
        if (bf > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // LR
        if (bf > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RR
        if (bf < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // RL
        if (bf < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    // ---------- Preorder ----------
    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {

        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        root = delete(root, 40);

        preorder(root);

        System.out.println();
    }
}
