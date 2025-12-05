import java.util.*;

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

class treesmethods {
    Node root;

    treesmethods() {
        this.root = null;
    }

    // Insertion (simple binary tree — insert at first available position)
    public void insert(int data) {
        Node newNode = new Node(data);

        if (root == null) {
            root = newNode;
            return;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {
            Node temp = q.poll();

            if (temp.left == null) {
                temp.left = newNode;
                return;
            } else {
                q.add(temp.left);
            }

            if (temp.right == null) {
                temp.right = newNode;
                return;
            } else {
                q.add(temp.right);
            }
        }
    }

    // inorder (left - node - right)
    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.data);
        inorder(node.right);
    }

    // preorder (node - left - right)
    public void preorder(Node node) {
        if (node == null) return;
        System.out.println(node.data);
        preorder(node.left);
        preorder(node.right);
    }

    // postorder (left - right - node)
    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data);
    }

    // height of tree
    public int heightoftree(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(heightoftree(node.left), heightoftree(node.right));
    }
}

public class AvlTree {
    public static void main(String[] args) {
        treesmethods t = new treesmethods();

        t.insert(10);
        t.insert(20);
        t.insert(47);
        t.insert(30);
        t.insert(76);
        t.insert(40);
        t.insert(1);
        t.insert(50);
        System.out.println("Inorder:");
        t.inorder(t.root);
        System.out.println("preoder:");
        t.preorder(t.root);
        System.out.println("postorder:");
        t.postorder(t.root);
        System.out.println("Height: " + t.heightoftree(t.root));
    }
}