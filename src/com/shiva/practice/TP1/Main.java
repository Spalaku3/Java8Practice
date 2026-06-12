package com.shiva.practice.TP1;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;

public class Main {



    public static void main(String[] args) {
        TreeNode left = new TreeNode(2);
        TreeNode right = new TreeNode(3);
        TreeNode root = new TreeNode(1, left,right);
        left.left = new TreeNode(4);
        left.right = new TreeNode(5);
        right.left = new TreeNode(6);
        right.right = new TreeNode(7);

        TreeNode left1 = new TreeNode(12);
        TreeNode right1 = new TreeNode(13);
        TreeNode root1 = new TreeNode(11, left1,right1);
        left1.left = new TreeNode(14);
        left1.right = new TreeNode(15);
        right1.left = new TreeNode(16);
        right1.right = new TreeNode(17);

        TreeNode left2 = new TreeNode(22);
        TreeNode right2 = new TreeNode(33);
        TreeNode root2 = new TreeNode(21, left2,right2);
        left2.left = new TreeNode(44);
        left2.right = new TreeNode(55);
        right2.left = new TreeNode(66);
        right2.right = new TreeNode(77);

        List<Integer> result =  new ArrayList<>();
        List<Integer> result1 =  new ArrayList<>();
        List<Integer> result2 =  new ArrayList<>();

        result  = inOrderTraversal(root,result);
        result1 = preOrderTraversal(root,result1);
        result2 = postOrderTraversal(root,result2);
        System.out.println(result);
        System.out.println(result1);
        System.out.println(result2);
    }

    public static List<Integer> inOrderTraversal(TreeNode root, List<Integer> result) {
        if(root != null) {
            inOrderTraversal(root.left,result);
            result.add(root.data);
            inOrderTraversal(root.right,result);
        }
        return result;
    }

    public static List<Integer> preOrderTraversal(TreeNode root1, List<Integer> result1){
        if(root1 != null){
            result1.add(root1.data);
            preOrderTraversal(root1.left,result1);
            preOrderTraversal(root1.right,result1);
        }
        return result1;
    }

    public static List<Integer> postOrderTraversal(TreeNode root2,List<Integer> result3){
        if(root2 != null){

            postOrderTraversal(root2.left,result3);
            postOrderTraversal(root2.right,result3);
            result3.add(root2.data);
        }
        return result3;
    }


}
