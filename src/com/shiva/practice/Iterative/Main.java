package com.shiva.practice.Iterative;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    static List<Integer> result = new ArrayList<>();
    public static void main(String []args){

      TreeNode left  = new TreeNode(2);
      TreeNode right = new TreeNode(3);
      TreeNode root = new TreeNode(1,left,right);
      left.left = new TreeNode(4);
      left.right = new TreeNode(5);
      right.left = new TreeNode(6);
      right.right = new TreeNode(7);

      result = inOrder(root);
      System.out.println(result);
    }

    public static List<Integer> inOrder(TreeNode root){
        TreeNode current = root;
        Stack<TreeNode> stack = new Stack<>();

        while(true) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            if(stack.isEmpty()) break;
            current = stack.pop();
            result.add(current.val);
            current = current.right;
        }
        return result;
    }
}
