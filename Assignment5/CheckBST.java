package Assignment5;

public class CheckBST {
    Node root;

    // Function to check BST
    boolean isBST(Node node, int min, int max) {
        if (node == null)
            return true;

        if (node.data <= min || node.data >= max)
            return false;

        return isBST(node.left, min, node.data) &&
                isBST(node.right, node.data, max);
    }

    public static void main(String[] args) {
        CheckBST tree = new CheckBST();

        // Creating a binary tree
        tree.root = new Node(50);
        tree.root.left = new Node(30);
        tree.root.right = new Node(70);
        tree.root.left.left = new Node(20);
        tree.root.left.right = new Node(40);

        if (tree.isBST(tree.root, Integer.MIN_VALUE, Integer.MAX_VALUE))
            System.out.println("The tree is a valid BST");
        else
            System.out.println("The tree is NOT a valid BST");
    }
}