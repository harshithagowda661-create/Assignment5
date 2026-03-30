package Assignment5;

public class BinaryTreeCountNodes {
    Node root;

    // Function to count nodes
    int countNodes(Node node) {
        if (node == null)
            return 0;

        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public static void main(String[] args) {
        BinaryTreeCountNodes tree = new BinaryTreeCountNodes();

        // Creating binary tree
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.println("Total number of nodes: " + tree.countNodes(tree.root));
    }
}