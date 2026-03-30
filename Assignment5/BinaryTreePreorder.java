package Assignment5;
public class BinaryTreePreorder {

    Node root;

    // Preorder Traversal (Root → Left → Right)
    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    public static void main(String[] args) {
        BinaryTreePreorder tree = new BinaryTreePreorder();

        // Creating binary tree
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.print("Preorder Traversal: ");
        tree.preorder(tree.root);
    }
}