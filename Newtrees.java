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

// SIMPLE QUEUE (no isEmpty, no notEmpty)
class MyQueue {
    Node[] arr = new Node[100];
    int front = 0;
    int rear = 0;

    void add(Node n) {
        arr[rear] = n;
        rear++;
    }

    Node get() {
        Node temp = arr[front];
        front++;
        return temp;
    }
}

class BinaryTree {
    Node root;

    BinaryTree() {
        this.root = null;
    }

    public void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.println(node.data + " ");
        inorder(node.right);
    }

    public void preorder(Node node) {
        if (node == null) return;
        System.out.println(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    public void postorder(Node node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data + " ");
    }

    public int countofnode(Node node) {
        if (node == null) return 0;
        return 1 + countofnode(node.left) + countofnode(node.right);
    }

    public int heightoftree(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(heightoftree(node.left), heightoftree(node.right));
    }

    public int sumofthenodedata(Node node) {
        if (node == null) return 0;
        return node.data + sumofthenodedata(node.left) + sumofthenodedata(node.right);
    }

    public int sumoftheleafnode(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return node.data;
        return sumoftheleafnode(node.left) + sumoftheleafnode(node.right);
    }

    // ---------------- DELETE NODE (No isEmpty, No notEmpty) ----------------

    public void deletenode(Node root, int key) {
        if (root == null) return;

        MyQueue q = new MyQueue();
        q.add(root);

        Node keyNode = null;
        Node temp = null;

        // level-order traversal using ONLY `front < rear`
        while (q.front < q.rear) {
            temp = q.get();

            if (temp.data == key) {
                keyNode = temp;
            }

            if (temp.left != null) q.add(temp.left);
            if (temp.right != null) q.add(temp.right);
        }

        if (keyNode == null) {
            System.out.println("Node not found.");
            return;
        }

        int x = temp.data;  // deepest node value
        deleteDeepest(root, temp);
        keyNode.data = x;   // replace key node
    }

    // delete the deepest node
    void deleteDeepest(Node root, Node delNode) {

        MyQueue q = new MyQueue();
        q.add(root);

        while (q.front < q.rear) {
            Node temp = q.get();

            if (temp.left != null) {
                if (temp.left == delNode) {
                    temp.left = null;
                    return;
                }
                q.add(temp.left);
            }

            if (temp.right != null) {
                if (temp.right == delNode) {
                    temp.right = null;
                    return;
                }
                q.add(temp.right);
            }
        }
    }
}

public class Newtrees {
    public static void main(String[] args) {

        BinaryTree a = new BinaryTree();

        a.root = new Node(1);
        a.root.left = new Node(2);
        a.root.right = new Node(3);
        a.root.left.left = new Node(4);
        a.root.left.right = new Node(5);
        a.root.right.left = new Node(6);
        a.root.right.right = new Node(7);

        System.out.println("inorder:");
        a.inorder(a.root);

        System.out.println("Deleting node 3...");
        a.deletenode(a.root, 3);

        System.out.println("Inorder after delete:");
        a.inorder(a.root);
    }
}
