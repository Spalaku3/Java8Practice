package com.shiva.practice.TP2;

import java.util.ArrayList;
import java.util.List;

class Solution {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
            this.right = null;
            this.left = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;
        public static TreeNode buildTree(int nodes[]){
            idx++;
            if(nodes[idx] == -1){
                return null;
            }
            TreeNode newNode = new TreeNode(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

    }

    public static void main(String[] args) {
        int nodes [] = { 1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        TreeNode root = tree.buildTree(nodes);
        levelOrder(root);
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        lelOrder(root,0, res);
        System.out.println(res);
        return res;
    }

    private static void lelOrder(TreeNode root,int l, List<List<Integer>> res){
        if(root == null) return;
        if(res.size()==l)
        {
            List<Integer>li=new ArrayList<>();
            li.add(root.val);
            res.add(li);
        }
        else
            res.get(l).add(root.val);
        lelOrder(root.left,l+1,res);
        lelOrder(root.right,l+1,res);
    }
}
