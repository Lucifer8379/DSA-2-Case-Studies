class AVLStudentDB {

    // AVL Tree Node
    static class Node {
        int rollNo;
        int height;
        Node left, right;

        Node(int rollNo) {
            this.rollNo = rollNo;
            this.height = 1;
        }
    }

    static class AVLTree {
        Node root;

        // Height of node
        int height(Node node) {
            return (node == null) ? 0 : node.height;
        }

        // Get balance factor
        int getBalance(Node node) {
            return (node == null) ? 0 : height(node.left) - height(node.right);
        }

        // Right Rotation
        Node rightRotate(Node y) {
            Node x = y.left;
            Node T2 = x.right;

            x.right = y;
            y.left = T2;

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

            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;

            return y;
        }

        // Insert node
        Node insert(Node node, int rollNo) {

            if (node == null)
                return new Node(rollNo);

            if (rollNo < node.rollNo)
                node.left = insert(node.left, rollNo);
            else if (rollNo > node.rollNo)
                node.right = insert(node.right, rollNo);
            else
                return node;

            node.height = 1 + Math.max(height(node.left), height(node.right));

            int balance = getBalance(node);

            // LL Case
            if (balance > 1 && rollNo < node.left.rollNo)
                return rightRotate(node);

            // RR Case
            if (balance < -1 && rollNo > node.right.rollNo)
                return leftRotate(node);

            // LR Case
            if (balance > 1 && rollNo > node.left.rollNo) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }

            // RL Case
            if (balance < -1 && rollNo < node.right.rollNo) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }

            return node;
        }

        // Find minimum value node
        Node minValueNode(Node node) {
            Node current = node;

            while (current.left != null)
                current = current.left;

            return current;
        }

        // Delete node
        Node delete(Node root, int rollNo) {

            if (root == null)
                return root;

            if (rollNo < root.rollNo)
                root.left = delete(root.left, rollNo);

            else if (rollNo > root.rollNo)
                root.right = delete(root.right, rollNo);

            else {

                if ((root.left == null) || (root.right == null)) {
                    Node temp = null;

                    if (temp == root.left)
                        temp = root.right;
                    else
                        temp = root.left;

                    if (temp == null) {
                        root = null;
                    } else {
                        root = temp;
                    }
                } else {

                    Node temp = minValueNode(root.right);

                    root.rollNo = temp.rollNo;

                    root.right = delete(root.right, temp.rollNo);
                }
            }

            if (root == null)
                return root;

            root.height = Math.max(height(root.left), height(root.right)) + 1;

            int balance = getBalance(root);

            // LL
            if (balance > 1 && getBalance(root.left) >= 0)
                return rightRotate(root);

            // LR
            if (balance > 1 && getBalance(root.left) < 0) {
                root.left = leftRotate(root.left);
                return rightRotate(root);
            }

            // RR
            if (balance < -1 && getBalance(root.right) <= 0)
                return leftRotate(root);

            // RL
            if (balance < -1 && getBalance(root.right) > 0) {
                root.right = rightRotate(root.right);
                return leftRotate(root);
            }

            return root;
        }

        // Search node
        boolean search(Node root, int rollNo) {

            if (root == null)
                return false;

            if (root.rollNo == rollNo)
                return true;

            if (rollNo < root.rollNo)
                return search(root.left, rollNo);

            return search(root.right, rollNo);
        }

        // Inorder Traversal
        void inorder(Node root) {
            if (root != null) {
                inorder(root.left);
                System.out.print(root.rollNo + " ");
                inorder(root.right);
            }
        }
    }

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        int[] rollNumbers = {50, 30, 70, 20, 40, 60, 80};

        System.out.println("=== STUDENT DATABASE SYSTEM ===\n");

        System.out.println("Inserting Roll Numbers:");
        for (int roll : rollNumbers) {
            System.out.print(roll + " ");
            tree.root = tree.insert(tree.root, roll);
        }

        System.out.println("\n\nAVL Tree Created Successfully\n");

        int searchRoll = 60;
        System.out.println("Searching Roll No: " + searchRoll);
        System.out.println("Result: " +
                (tree.search(tree.root, searchRoll) ? "Found" : "Not Found"));

        int deleteRoll = 30;
        System.out.println("\nDeleting Roll No: " + deleteRoll);

        tree.root = tree.delete(tree.root, deleteRoll);

        System.out.println("Record Deleted Successfully\n");
        System.out.println("AVL Tree Rebalanced\n");

        System.out.println("Inorder Traversal:");
        tree.inorder(tree.root);

        System.out.println("\n\nHeight of AVL Tree: " +
                tree.root.height);

        System.out.println("\nPerformance Summary:");
        System.out.println("Search Time    : O(log n)");
        System.out.println("Insertion Time : O(log n)");
        System.out.println("Deletion Time  : O(log n)");
    }
}