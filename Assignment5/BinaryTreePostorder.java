package Assignment5;
public class BinaryTreePostorder {
    Node root;

    // Postorder Traversal (Left → Right → Root)
    void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    public static void main(String[] args) {
        BinaryTreePostorder tree = new BinaryTreePostorder();

        // Creating binary tree
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.print("Postorder Traversal: ");
        tree.postorder(tree.root);
    }
}