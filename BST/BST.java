package BST;
import java.util.*;

public class BST {
    // Node structure
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // insert elmt
    public static Node insert(Node root, int val) {
        // base case
        if (root == null) {
            root = new Node(val);
            return root;
        }

        // cnditions
        if (root.data > val) {
            // left subtree
            root.left = insert(root.left, val);
        } else {
            // right subtree
            root.right = insert(root.right, val);
        }

        return root;

    }

    // Inorder
    public static void inOrder(Node root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    // Search key in BST O(H) ; H is a height of tree
    public static boolean search(Node root, int key) {
        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        if (root.data > key) {
            return search(root.left, key);
        } else {
            // right subtree
            return search(root.right, key);
        }

    }

    // Delete Node
    public static Node deleteNode(Node root, int val) {
        // search node
        if (root.data > val) {
            root.left = deleteNode(root.left, val);
        } else if (root.data < val) {
            root.right = deleteNode(root.right, val);
        } else { // voilla
                 // case 1- leaf nodes
            if (root.left == null && root.right == null) {
                return null;
            }

            // case 2- one child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // case 3 - both children
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = deleteNode(root.right, IS.data);

        }

        return root;
    }

    // Inorder successor for deleteNode
    public static Node findInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // Print in range
    public static void printRange(Node root, int k1, int k2) {
        // base case
        if (root == null) {
            return;
        }

        if (root.data >= k1 && root.data <= k2) {
            printRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printRange(root.right, k1, k2);
        } else if (root.data < k1) {
            printRange(root.right, k1, k2);
        } else {
            printRange(root.left, k1, k2);
        }

    }

    // print Root to Leaf
    public static void printRoot2Leaf(Node root, ArrayList<Integer> path) {
        // base
        if (root == null) {
            return;
        }

        path.add(root.data);

        if (root.left == null && root.right == null) { // leaaf nodes
            printPath(path);
        }
        printRoot2Leaf(root.left, path);
        printRoot2Leaf(root.right, path);
        path.remove(path.size() - 1);

    }

    // printPath for printRoot2Leaf
    public static void printPath(ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + "->");
        }
        System.out.println("Null");
    }

    // BST -> valid or Invalid
    public static boolean isValidBST(Node root, Node min, Node max) { 
        // base
        if (root == null) {
            return true;
        }

        // chesk-> return True if Node lies b/w min & max value another false .
        if (min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data >= max.data) {
            return false;
        }

        return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    }

    // Mirror of a BST
    public static Node createMirror(Node root) {
        // base
        if (root == null) {
            return null;
        }

        Node leftMirror = createMirror(root.left);
        Node rightMirror = createMirror(root.right);

        root.left = rightMirror;
        root.right = leftMirror;

        return root;

    }

    // pre Order
    public static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // create Sorted array to Balanced BST : [TC = O(n), SC = O(log(n))]
    public static Node sortedArrToBalancedBST(int[] arr, int st, int end) {
        // base
        if (st > end) {
            return null;
        }

        int mid = (st + end) / 2;
        Node root = new Node(arr[mid]);
        root.left = sortedArrToBalancedBST(arr, st, mid - 1);
        root.right = sortedArrToBalancedBST(arr, mid + 1, end);

        return root;
    }

    // get inorder for balanced BST
    public static void getInorder(ArrayList<Integer> arr, Node root) {
        if (root == null) {
            return;
        }

        getInorder(arr, root.left);
        arr.add(root.data);
        getInorder(arr, root.right);

    }

    // createBSt for balanced BST
    public static Node createBST(ArrayList<Integer> inorder, int st, int end) {
        // base
        if (st > end) {
            return null;
        }

        int mid = (st + end) / 2;
        Node root = new Node(inorder.get(mid));
        root.left = createBST(inorder, st, mid - 1);
        root.right = createBST(inorder, mid + 1, end);
        return root;
    }

    // balance BST // TC O(n)
    public static Node balanceBST(Node root) {
        // inOrder sequence --> O(n)
        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(inorder, root);
        // sorted arr ---> ballanced BSt -->O(n)
        root = createBST(inorder, 0, inorder.size() - 1);

        return root;
    }

    // Info class for largest BST
    static class Info {
        boolean isBST;
        int size;
        int min;
        int max;

        public Info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }

    public static int maxsize = 0;

    // largest BST in BT [ TC O(n)] [SC O(H)]   
    public static Info largestBST(Node root) {
        // base
        if (root == null) {
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);

        int size = leftInfo.size + rightInfo.size + 1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

        // BST conditions
        if (root.data <= leftInfo.max || root.data >= rightInfo.min) {
            return new Info(false, size, min, max);
        }

        if (leftInfo.isBST && rightInfo.isBST) {
            maxsize = Math.max(maxsize, size);
            return new Info(true, size, min, max);
        }

        return new Info(false, size, min, max);

    }

    // Merge2BSTs
    public static Node merge2BSTs(Node root1, Node root2) {
        // step1
        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(arr1, root1);

        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(arr2, root2);

        int i = 0, j = 0;
        ArrayList<Integer> merge = new ArrayList<>();

        while (i < arr1.size() && j < arr2.size()) {
            if (arr1.get(i) <= arr2.get(j)) {
                merge.add(arr1.get(i));
                i++;
            } else {
                merge.add(arr2.get(j));
                j++;
            }
        }

        while (i < arr1.size()) {
            merge.add(arr1.get(i));
            i++;
        }

        while (j < arr2.size()) {
            merge.add(arr2.get(j));
            j++;
        }

        return createBST(merge, 0, merge.size() - 1);

    }

    public static void main(String[] args) {
        // int[] values = { 8, 5, 3, 6, 10, 11, 14 };
        // Node root = null;

        // for (int i = 0; i < values.length; i++) {
        // root = insert(root, values[i]);
        // }

        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.left.right = new Node(4);

        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12);

        Node root = merge2BSTs(root1, root2);

        preOrder(root);

    }

}
