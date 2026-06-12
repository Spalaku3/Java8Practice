package com.shiva.practice.Trees;

import java.util.Scanner;

public class BinaryTree {

    static Scanner sc = null;
    public static void main(String[] args) {
        sc = new Scanner(System.in);

       Node root = createTree();
       System.out.print("Enter the number of nodes: ");
        inOrder(root);
        System.out.println();
        preOrder(root);
        System.out.println();
        postOrder(root);
        System.out.println();
        int max=maximumNo(root);
        System.out.println("Maximum no of nodes is: " + max);


    }

    public  static Node createTree(){
        Node root = null;
        System.out.println("Enter the data of the tree: " );
        int data = sc.nextInt();

        if(data == -1) return null;

        root = new Node(data);

        System.out.println("Enter the left data of the tree: " + data);
        root.left = createTree();
        System.out.println("Enter the right data of the tree: " + data);
        root.right = createTree();

        inOrder(root);
        preOrder(root);
        postOrder(root);
    return root;
    }

    static void inOrder(Node root){
        if(root == null) return;

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    static void preOrder(Node root){
        if(root == null) return;
        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static void postOrder(Node root){
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    static int maximumNo(Node root){
        if(root == null) return 0;

        return Math.max(root.data, Math.max(maximumNo(root.left), maximumNo(root.right)));
    }

    // Level Order Traversal using Recursion
    static void printCurrentLevel(Node root, int level){
        if(root == null) return;
        if(level == 1){
            System.out.print(root.data + " ");
        }
        if(level > 1){
            printCurrentLevel(root.left, level-1);
            printCurrentLevel(root.right, level-1);
        }
    }
}
