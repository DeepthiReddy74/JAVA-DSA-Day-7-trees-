import java.util.*;
class Node {
    int data;      
    Node left;     
    Node right;    
    int height;    // height of this node
    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
        this.height = 1; 
    }
}
// AVL Tree class
class Avl {
    Node root;
    // Insert a key into the AVL tree
    Node insert(Node node, int key) {
        //Perform normal BST insertion
        if (node == null)
            return new Node(key);

        if (key < node.data)
            node.left = insert(node.left, key);   // insert in left subtree
        else if (key > node.data)
            node.right = insert(node.right, key); // insert in right subtree
        else
            return node;
        // Update height of the current node
        node.height = 1 + Math.max(height(node.left), height(node.right));
        //Calculate balance factor
        int balance = getbalance(node);
        // Check for imbalance and fix using rotations

        // Case 1: Left Left
        if (balance > 1 && key < node.left.data)
            return rightRotate(node);

        // Case 2: Right Right
        if (balance < -1 && key > node.right.data)
            return leftRotate(node);

        // Case 3: Left  and Right
        if (balance > 1 && key > node.left.data) {
            node.left = leftRotate(node.left);  
            return rightRotate(node);           
        }

        // Case 4: Right and  Left
        if (balance < -1 && key < node.right.data) {
            node.right = rightRotate(node.right); 
            return leftRotate(node);               
        }

        return node; 
    }
    // Right Rotation
    Node rightRotate(Node y) {
        Node x = y.left;  
        Node T2 = x.right; 
        x.right = y;
        y.left = T2;
        // update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    // Left Rotation
    Node leftRotate(Node x) {
        Node y = x.right;   
        Node T2 = y.left;   
        y.left = x;
        x.right = T2;
        // update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }
    // Get height of a node
    int height(Node n) {
        if (n == null)
            return 0;
        return n.height;
    }
    // Get balance factor of a node
    int getbalance(Node n) {
        if (n == null)
            return 0;
        return height(n.left) - height(n.right);
    }
    //Inorder  (Left - Node - Right)
    public void inorder(Node node) {
        if (node == null)
            return;
        inorder(node.left);
        System.out.println(node.data + " ");
        inorder(node.right);
        System.out.println("Node: " + node.data + "  Height: " + node.height +" Balance: " + getbalance(node));
    }
    //preorder(node-left-right)
    public void preorder(Node node)
    {
        if(node==null)
            return;
        System.out.println(node.data+" ");
        preorder(node.left);
        preorder(node.right);
        System.out.println("Node: " + node.data + "  Height: " + node.height +" Balance: " + getbalance(node));
    }
    //postorder(left-right-node)
    public void postorder(Node node)
    {
        if(node==null)
            return;
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data+" ");
        System.out.println("Node: " + node.data + "  Height: " + node.height +" Balance: " + getbalance(node));
    }
}
// Main class
public class newavl {
    public static void main(String[] args) {
        Avl t = new Avl();
        int[] arr = {10, 20, 46, 78, 64, 85, 32};
        for (int x : arr)
            t.root = t.insert(t.root, x);
        // print inorder traversal
        System.out.println("=======================Inorder Traversal=================================");
        t.inorder(t.root);
        System.out.println("===========================preorder traversal===========================");
        t.preorder(t.root);
        System.out.println("=============================postorder traversal==============================");
        t.postorder(t.root);

    }
}
