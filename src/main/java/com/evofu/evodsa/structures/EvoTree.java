/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.structures;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Enhanced Binary Tree structure for EvoEasyDSA.
 */
public class EvoTree {
    public TreeNode root;

    public static class TreeNode {
        public Object val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(Object val) {
            this.val = val;
        }
    }

    public static EvoTree fromArray(Object[] values) {
        if (values == null || values.length == 0) return new EvoTree();
        EvoTree tree = new EvoTree();
        tree.root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(tree.root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode curr = queue.poll();
            if (values[i] != null) {
                curr.left = new TreeNode(values[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                curr.right = new TreeNode(values[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return tree;
    }
}
