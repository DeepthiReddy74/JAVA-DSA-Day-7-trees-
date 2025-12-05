class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
class BinarysearchtreeMethods {
    Node root = null;
    // insertion in the binary search tree
    public Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (root.data > data) {
            root.left = insert(root.left, data);
        } else {
            root.right = insert(root.right, data);
        }
        return root;
    }
    // inorder = left - node - right
    public void inorder(Node node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }
    // preorder = node - left - right
    public void preorder(Node node) {
        if (node == null) {
            return;
        }
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }
    // postorder = left - right - node
    public void postorder(Node node) {
        if (node == null) {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }
    // searching node
    public String search(Node root, int value) {
        if (root == null) {
            return "not found in the tree";
        }
        if (root.data == value) {
            return "found in root";
        }
        if (value < root.data) {
            return search(root.left, value);
        } else {
            return search(root.right, value);
        }
    }
    // minimum value
    public int minvalue(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.data;
    }
    // maximum value
    public int maxvalue(Node root) {
        while (root.right != null) {
            root = root.right;
        }
        return root.data;
    }
    // deleting the particular node
    public Node deletebyvalue(Node root, int value) {
        if (root == null) {
            return null;
        }

        if (value < root.data) {
            root.left = deletebyvalue(root.left, value);
        }
        else if (value > root.data) {
            root.right = deletebyvalue(root.right, value);
        }
        else {
            // Case 1: No child
            if (root.left == null && root.right == null) {
                return null;
            }
            // Case 2: One child
            else if (root.left == null) {
                return root.right;
            }
            else if (root.right == null) {
                return root.left;
            }
            // Case 3: Two children
            int min = minvalue(root.right);
            root.data = min;
            root.right = deletebyvalue(root.right, min);
        }
        return root;
    }
    // reflect (mirror) tree
    public void reflect(Node root) {
        if (root == null)
            return;
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
        reflect(root.left);
        reflect(root.right);
    }
}
public class Binarysearchtree {
    public static void main(String[] args) {
        BinarysearchtreeMethods a = new BinarysearchtreeMethods();
        a.root = a.insert(a.root, 5);
        a.root = a.insert(a.root, 3);
        a.root = a.insert(a.root, 1);
        a.root = a.insert(a.root, 10);
        a.root = a.insert(a.root, 7);
        a.root = a.insert(a.root, 4);
        a.root = a.insert(a.root, 9);
        System.out.println("Inorder:");
        a.inorder(a.root);
        System.out.println();
        System.out.println("Preorder:");
        a.preorder(a.root);
        System.out.println();
        System.out.println("Postorder:");
        a.postorder(a.root);
        System.out.println();
        System.out.println("Searching:");
        System.out.println(a.search(a.root, 7));
        System.out.println(a.search(a.root, 47));
        System.out.println("Minimum value:");
        System.out.println(a.minvalue(a.root));
        System.out.println("Maximum value:");
        System.out.println(a.maxvalue(a.root));
        System.out.println("Deleting value 7:");
        a.root = a.deletebyvalue(a.root, 7);
        a.inorder(a.root);
        System.out.println();
        System.out.println("Deleting value 10:");
        a.root = a.deletebyvalue(a.root, 10);
        a.inorder(a.root);
        System.out.println();
        System.out.println("Mirroring the tree:");
        a.reflect(a.root);
        a.inorder(a.root);
        System.out.println();
    }
}
