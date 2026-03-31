public class Main {
    public static void main(String[] args) {
        BST tree = new BST();
        tree.insert(10);
        tree.insert(7);
        tree.insert(13);
        tree.insert(16);
        tree.insert(3);
        tree.insert(6);

        System.out.print("Inorder traversal: ");
        tree.inorderRecursive(tree.root);
    }
}
