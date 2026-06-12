package com.shiva.practice.TopViewofBinaryTree;

import com.sun.source.tree.Tree;

import java.util.Map;
import java.util.TreeMap;

public class TopViewofBinary {

    public static void main(String [] args){
        TreeNode left = new TreeNode(2);
        TreeNode right = new TreeNode(3);
        TreeNode root = new TreeNode(1, left, right);
        left.left = new TreeNode(4);
        left.right = new TreeNode(5);
        right.left = new TreeNode(6);
        right.right = new TreeNode(7);

        Map<Integer, TreeNode> tm = new TreeMap<>();
        topView(root,tm,0);
        for(Map.Entry<Integer,TreeNode> e:tm.entrySet()){
            System.out.print(e.getValue().val+"->");
        }

    }

    private static void topView(TreeNode root, Map<Integer, TreeNode> tm, int hd) {
        if(root == null) return;

        tm.put(hd,root);
        topView(root.left,tm,hd-1);
        topView(root.right,tm,hd+1);
    }
}
