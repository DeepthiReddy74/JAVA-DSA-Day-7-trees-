 import java.util.*;
 class Node
{
int data;
Node left;
Node right;
Node(int data)
{
    this.data=data;
    this.left=null;
    this.right=null;
}
}
class BinaryTree
{
    Node root;
    BinaryTree()
    {
        this.root=null;
    }
    //inorder=left-node-right
    public void inorder (Node node)
    {
        if(node ==null)
        {
            return;
        }
        inorder(node.left);
        System.out.println(node.data+" ");
        inorder(node.right);
    }
    //preorder=node-left-right
    public void preorder(Node node)
    {
        if(node==null)
        {
            return;
        }
        System.out.println(node.data+" ");
        preorder(node.left);
        preorder(node.right);
    }
    //postorder=left-right-node
    public void postorder(Node node)
    {
        if(node==null)
        {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.println(node.data+" ");
}
//counting the number of the nodes in the tree
public int countofnode(Node node)
{
    if(node==null)
    {
        return 0;

    }
    return 1+countofnode(node.left)+countofnode(node.right);
}
// height of the tree
public int heightoftree(Node node)
{
    if(node==null)
    {
        return 0;
    }
    return 1+ Math.max(heightoftree(node.left),countofnode(node.right));
}
//sum of the all nodes in the tree
public int sumofthenodedata(Node node)
{
    if(node==null)
    {
        return 0;
    }
    return node.data+sumofthenodedata(node.left)+sumofthenodedata(node.right);
}
// sum of the laef nodes in the tree
public int sumoftheleafnode(Node node)
{
    if(node==null){
        return 0;
    }

if(node.left==null&&node.right==null)
{
    return 1;
}
return sumoftheleafnode(node.left)+sumoftheleafnode(node.right);
}
//deleting the node in the tree
public  void deletenode(Node node)
{
    if(node==null)
    {
        return ;
    }

}
}
public class Trees{
    public static void main(String[] args) {
    BinaryTree a=new BinaryTree(); 
    a.root=new Node(1);
    a.root.left=new Node(2);
    a.root.right=new Node(3);
    a.root.left.left=new Node(4);
    a.root.left.right=new Node(5);
    a.root.right.left=new Node(6);
    a.root.right.right=new Node(7);
    System.out.print("inorder:");
    a.inorder(a.root);
    System.out.print("preorder:");
    a.preorder(a.root);
    System.out.print("postorder:");
    a.postorder(a.root);
    System.out.println("count of the nodes in the tree:");
    System.out.println(a.countofnode(a.root));
    System.out.println("height of the tree:");
    System.out.println(a.heightoftree(a.root));
    System.out.println("s um of the nodes:");
    System.out.println(a.sumofthenodedata((a.root)));
    System.out.println("sum of the leaf nodes:");
    System.out.println(a.sumoftheleafnode(a.root));
}
}