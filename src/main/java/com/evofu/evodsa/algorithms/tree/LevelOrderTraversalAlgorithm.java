/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.tree;

import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.EvoTree;
import java.util.*;

/**
 * Binary Tree Level Order Traversal.
 */
public class LevelOrderTraversalAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        EvoTree tree = (EvoTree) inputs[0];
        if (tree == null || tree.root == null) return new LeetSolution(new ArrayList<>());

        List<List<Object>> result = new ArrayList<>();
        Queue<EvoTree.TreeNode> queue = new LinkedList<>();
        queue.add(tree.root);

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting level order traversal...");

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Object> currentLevel = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                EvoTree.TreeNode node = queue.poll();
                currentLevel.add(node.val);
                if (node.left != null) queue.add(node.left);
                if (node.right != null) queue.add(node.right);
            }
            result.add(currentLevel);
            solution.addStep("Level " + result.size() + " processed: " + currentLevel);
        }

        return new LeetSolution(result);
    }
}
