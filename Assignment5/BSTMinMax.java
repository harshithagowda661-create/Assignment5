package Assignment5;
class Node {
    int data;
    Node left, right;

    Node(int value) {
        data = value;
        left = right = null;
    }
}
public class BSTMinMax {
    Node root;

    // Insert function
    Node insert(Node root, int key) {
        if (root == null)
            return new Node(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);

        return root;
    }

    // Find Minimum
    int findMin(Node root) {
        if (root == null)
            throw new RuntimeException("Tree is empty");

        while (root.left != null)
            root = root.left;

        return root.data;
    }

    // Find Maximum
    int findMax(Node root) {
        if (root == null)
            throw new RuntimeException("Tree is empty");

        while (root.right != null)
            root = root.right;

        return root.data;
    }

    public static void main(String[] args) {
        BSTMinMax tree = new BSTMinMax();

        // Creating BST
        tree.root = tree.insert(tree.root, 50);
        tree.insert(tree.root, 30);
        tree.insert(tree.root, 70);
        tree.insert(tree.root, 20);
        tree.insert(tree.root, 40);
        tree.insert(tree.root, 60);
        tree.insert(tree.root, 80);

        System.out.println("Minimum element: " + tree.findMin(tree.root));
        System.out.println("Maximum element: " + tree.findMax(tree.root));
    }
}