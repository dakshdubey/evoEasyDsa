/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.tree;

import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.EvoTree;

/**
 * Lowest Common Ancestor (LCA) in a Binary Tree.
 */
public class LowestCommonAncestorAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        EvoTree tree = (EvoTree) inputs[0];
        EvoTree.TreeNode p = (EvoTree.TreeNode) inputs[1];
        EvoTree.TreeNode q = (EvoTree.TreeNode) inputs[2];

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Searching for LCA of nodes with values " + p.val + " and " + q.val);

        EvoTree.TreeNode result = findLCA(tree.root, p, q);
        solution.addStep("LCA found with value: " + (result != null ? result.val : "null"));
        
        return new LeetSolution(result);
    }

    private EvoTree.TreeNode findLCA(EvoTree.TreeNode root, EvoTree.TreeNode p, EvoTree.TreeNode q) {
        if (root == null || root == p || root == q) return root;

        EvoTree.TreeNode left = findLCA(root.left, p, q);
        EvoTree.TreeNode right = findLCA(root.right, p, q);

        if (left != null && right != null) return root;
        return left != null ? left : right;
    }
}
