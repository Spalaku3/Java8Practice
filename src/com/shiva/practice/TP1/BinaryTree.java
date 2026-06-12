package com.shiva.practice.TP1;

class BinaryTree {
    TreeNode root;

    void printInOrder(TreeNode node) {
        if (node == null) {
            return;
        }

        // Recur on left subtree
        printInOrder(node.left);

        // Print the node's data
        System.out.print(node.data + " ");

        // Recur on right subtree
        printInOrder(node.right);
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = new TreeNode(1);
        tree.root.left = new TreeNode(2);
        tree.root.right = new TreeNode(3);
        tree.root.left.left = new TreeNode(4);
        tree.root.left.right = new TreeNode(5);

        System.out.println("Inorder traversal of binary tree is ");
        tree.printInOrder(tree.root);
    }
}
