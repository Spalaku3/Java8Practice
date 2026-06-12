package com.shiva.practice.LevelOrderTraversal;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LevelOrder {

    static List<List<Integer>> result = new ArrayList<>();
    public static void main(String [] args){
        TreeNode left = new TreeNode(8);
        TreeNode right = new TreeNode(4);
        TreeNode root = new TreeNode(2,left,right);
        left.right = new TreeNode(3, new TreeNode(6),new TreeNode(7));
        right.left = new TreeNode(5, null,new TreeNode(9));

        result = levelOrderTraversal(root);
        System.out.println(result);
    }

    private static List<List<Integer>> levelOrderTraversal(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            int size = queue.size();
            List<Integer> ls = new ArrayList<>();
            while(size-- > 0){
                TreeNode curr = queue.remove();
                System.out.print(curr.val+"->");
                ls.add(curr.val);
                if(curr.left != null) queue.add(curr.left);
                if(curr.right != null) queue.add(curr.right);
            }
            result.add(ls);
        }
        return result;
    }
}
