class Node{
    int data;
    Node left;
    Node right;

    public Node(int data) {
        this.data = data;
    }
}
//Binary tree class
public class BST {
    //Every tree starts with a root
    Node root;

    public void insert(int data){
        root=insertRecursive(root,data);//Start inserting from the root

    }

    public Node insertRecursive(Node root, int data){
        if(root==null)
            root=new Node(data);
        else if(data<root.data)
            root.left=insertRecursive(root.left,data);
        else if(data>root.data)
            root.right=insertRecursive(root.right,data);
        return root;

    }
    public void inorderRecursive(Node root) {
        if (root == null) return;
        inorderRecursive(root.left);
        System.out.print(root.data + " ");
        inorderRecursive(root.right);
    }

}
