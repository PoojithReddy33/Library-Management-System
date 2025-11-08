package libraryManagementSystem;

public class BookBST {
    private BSTNode root;

    public BookBST() {
        root = null;
    }

    // Insert Book
    public void insert(String key) {
        root = insertRec(root, key);
    }

    private BSTNode insertRec(BSTNode root, String key) {
        if (root == null) {
            root = new BSTNode(key);
            return root;
        }

        if (key.compareTo(root.key) < 0)
            root.left = insertRec(root.left, key);
        else if (key.compareTo(root.key) > 0)
            root.right = insertRec(root.right, key);
        else
            System.out.println("Book already exists.");

        return root;
    }

    // Search Book
    public boolean containsNode(String value) {
        return containsNodeRecursive(root, value);
    }

    private boolean containsNodeRecursive(BSTNode current, String key) {
        if (current == null) {
            return false;
        }
        if (key.equalsIgnoreCase(current.key)) {
            return true;
        }

        return key.compareTo(current.key) < 0
                ? containsNodeRecursive(current.left, key)
                : containsNodeRecursive(current.right, key);
    }

    public void deleteKey(String key) {
        root = deleteRec(root, key);
    }

    private BSTNode deleteRec(BSTNode root, String key) {
        if (root == null) return root;

        if (key.compareTo(root.key) < 0)
            root.left = deleteRec(root.left, key);
        else if (key.compareTo(root.key) > 0)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    private String minValue(BSTNode root) {
        String minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    // Print Books Inorder
    public void printInorder() {
        printInorder(root);
        System.out.println();
    }

    private void printInorder(BSTNode node) {
        if (node == null)
            return;

        printInorder(node.left);
        System.out.print(node.key + "        ");
        printInorder(node.right);
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(BSTNode root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.key);
            inorderRec(root.right);
        }
    }
}