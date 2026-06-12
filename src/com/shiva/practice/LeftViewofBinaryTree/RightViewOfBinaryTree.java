package com.shiva.practice.LeftViewofBinaryTree;

import java.util.ArrayList;
import java.util.List;

public class RightViewOfBinaryTree {
    public static  void main(String [] args){
    TreeNode left = new TreeNode(3);
    TreeNode right = new TreeNode(5);
    TreeNode root = new TreeNode(4, left, right);
    left.left = new TreeNode(2);
    left.right = new TreeNode(1, new TreeNode(6), new TreeNode(7));

    List<TreeNode> result  = new ArrayList<>();



    rightViewOfBinaryTree(root,0, result);
    System.out.println("Right View of Binary Tree : ");
        for(TreeNode curr: result){
        System.out.print(curr.val + " -> ");
    }
}


private static void rightViewOfBinaryTree(TreeNode root, int level, List<TreeNode> result) {

    if (root == null) return;

    if (level == result.size()) {
        result.add(root);
    }

    rightViewOfBinaryTree(root.right, level + 1, result);
    rightViewOfBinaryTree(root.left, level + 1, result);
}
}
