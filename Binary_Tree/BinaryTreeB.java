package Binary_Tree;
import java.util.*;
import java.util.LinkedList;

public class BinaryTreeB {
    // Node
    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // binary tree
    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1 ) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        // Preorder [TC: O(n)]
        public static void preorder(Node root) {
            if (root == null) {
                System.out.println("-1");
                return;
            }
            System.out.println(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        // Inorder O(n)
        public static void inOrder(Node root) {
            if (root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }

        // postOrder O(n)
        public static void postOrder(Node root) {
            if (root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }

        // level Order  [TC: O(n)]
        public static void levelOrder(Node root) {
            if (root == null) {
                return;
            }

            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);

            while (!q.isEmpty()) {
                Node currNode = q.remove();
                if (currNode == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data + " ");
                    if (currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if (currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }
    }

    // Height of a tree
    public static int Height(Node root) {
        if (root == null) {
            return 0;
        }
        // calc height of left & right subtree of each Node Recursively
        int leftHeight = Height(root.left);
        int rightHeight = Height(root.right);

        int height = Math.max(leftHeight, rightHeight) + 1;

        return height;
    }
    
    // sum of tree
    public static int Sum(Node root) {
        if (root == null) {
            return 0;
        }
        int leftsum = Sum(root.left);
        int rightsum = Sum(root.right);

        return leftsum + rightsum + root.data;
    }

    // Diameter of tree (O(n^2))
    // M 1
    public static int diameter2(Node root) {
        if (root == null) {
            return 0;
        }

        int leftD = diameter2(root.left);
        int lh = Height(root.left);
        int rightD = diameter2(root.right);
        int rh = Height(root.right);

        int selfD = lh + rh + 1;

        return Math.max(selfD, Math.max(leftD, rightD));
    }

    // Info class for diameter
    static class Info {
        int diam;
        int ht;

        public Info(int diam, int ht) {
            this.diam = diam;
            this.ht = ht;
        }
    }

    // M 2
    public static Info diameter(Node root) { // O(n)
        if (root == null) {
            return new Info(0, 0);
        }
        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, ht);
    }
 
    // identical or not
    public static boolean isIdentical(Node node, Node subroot) {
        if (node == null && subroot == null) {
            return true;
        } else if (node == null || subroot == null || node.data != subroot.data) { // condn for non identical
            return false;
        }

        if (!isIdentical(node.left, subroot.left)) {
            return false;
        }
        if (!isIdentical(node.right, subroot.right)) {
            return false;
        }

        return true;

    }

    // Subtree of tree
    public static boolean isSubtree(Node root, Node subroot) {
        if (root == null) {
            return false;
        }

        if (root.data == subroot.data) {
            if (isIdentical(root, subroot)) {
                return true;
            }
        }

        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);
    }

    // Info class
    static class Info1 {
        Node node;
        int hd;

        public Info1(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    // top view of a tree
    public static void topView(Node root) {
        // Level order
        Queue<Info1> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();

        int min = 0, max = 0;
        q.add(new Info1(root, 0));
        q.add(null);

        while (!q.isEmpty()) {
            Info1 curr = q.remove();
            if (curr == null) {
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if (!map.containsKey(curr.hd)) { // first  time my hd is occuring 
                    map.put(curr.hd, curr.node);
                }

                if (curr.node.left != null) {
                    q.add(new Info1(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }

                if (curr.node.right != null) {
                    q.add(new Info1(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);
                }
            }
        }
        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
    }

    //print nodes of Kth level => O(n)
    public static void Klevel(Node root, int level, int k) {
        //base 
        if (root == null) {
            return;
        }

        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }

        Klevel(root.left, level + 1, k);
        Klevel(root.right, level + 1, k);

    }

    // Get path for lca 
    public static boolean getpath(Node root, int n, ArrayList<Node> path) {

        if (root == null) {
            return false;
        }

        path.add(root);

        if (root.data == n) {
            return true;
        }

        boolean foundleft = getpath(root.left, n, path);
        boolean foundRight = getpath(root.right, n, path);

        if (foundleft || foundRight) {
            return true;
        }

        path.remove(path.size() - 1);
        return false;

    }

    // Last common ansester (Approach1)[TC = O(n)] , [takes extra space ]
    public static Node lca(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getpath(root, n1, path1);
        getpath(root, n2, path2);

        // last common ansester 
        int i = 0;
        for (; i < path1.size() && i < path2.size(); i++) {
            if (path1.get(i) != path2.get(i))
                break;
        }

        Node lca = path1.get(i - 1);

        return lca;
    }

    //  Last common ansester (Approach 2)  [TC = O(n)]
    public static Node lca2(Node root, int n1, int n2) {

        if (root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftlca = lca2(root.left, n1, n2);
        Node rightlca = lca2(root.right, n1, n2);

        if (rightlca == null) {
            return leftlca;
        }

        if (leftlca == null) {
            return rightlca;
        }

        return root;

    }

    //lac Distance 
    public static int lcaDist(Node root, int n) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        } else if (leftDist == -1) {
            return rightDist + 1;
        } else {
            return leftDist + 1;
        }
    }

    //Min distance b/w 2 leaves  [TC = O(n)]
    public static int minDist(Node root, int n1, int n2) {
        Node lca = lca2(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }

    //Kth Ancester of Node [TC = O(n)]
    public static int KAncester(Node root, int n, int k) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;
        }

        int leftDist = KAncester(root.left, n, k);
        int rightDist = KAncester(root.right, n, k);

        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }

        int max = Math.max(leftDist, rightDist);
        if (max + 1 == k) {
            System.out.println(root.data);
        }

        return max + 1;
    }

    //Transform {after modification traverse tree in preorder (use preorder fun.) and print Tree } 
    // [TC=O(n)]
    public static int transform(Node root) {
        if (root == null) {
            return 0;
        }

        int leftSum = transform(root.left);
        int rightSum = transform(root.right);

        int data = root.data;

        int newleft = root.left == null ? 0 : root.left.data;
        int newright = root.right == null ? 0 : root.right.data;

        root.data = newleft + leftSum + newright + rightSum;

        return data;
    }

    // preorder O(n)
    public static void preOrder(Node root) {
        if (root == null) { // base
            System.out.print(-1 + " ");
            return;
        }
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // Invert Binary tree 
    public static Node Mirror(Node root) {

        if (root == null) {
            return null;
        }

        Node leftNode = Mirror(root.left);
        Node rightNode = Mirror(root.right);

        //int data = root.data;
        root.left = rightNode;
        root.right = leftNode;

        return root;

    }

    //Delete leaf nodes with value 'x'
    public static Node DeleteLeaves(Node root, int x) {
        
        if (root == null) {
            return null;
        }

         root.left = DeleteLeaves(root.left, x);
         root.right = DeleteLeaves(root.right, x);
        // uper , leftNode or rightNode nhi use krna hai blki root.left & root.right use krna hai , kyuki hme Node ki value access krni h 
        // na ki reference .
                
        // check conditios
        if (root.left == null && root.right == null && root.data == x) {
            return null;
        }

        return root;
    }


    //

    // 
   
    
    // main
    public static void main(String[] args) {
        
    //     int nodes[] = { 1, 2, 4, -1, -1, 3, -1, 6 };
    //     BinaryTree tree = new BinaryTree();
    //    Node root = tree.buildTree(nodes);
    //    System.out.println(Sum(root));

        Node root = new Node(1);
        root.left = new Node(3);
        root.right = new Node(3);
        root.left.left = new Node(3);
        root.left.right = new Node(2) ; 
       
      



       

       
    }

}



