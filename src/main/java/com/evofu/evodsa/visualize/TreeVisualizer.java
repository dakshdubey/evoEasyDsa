/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.visualize;

import com.evofu.evodsa.structures.EvoTree;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Visualizes a binary tree in a beautiful ASCII vertical format.
 */
public class TreeVisualizer implements Visualizer {
    @Override
    public void visualize(Object structure) {
        if (!(structure instanceof EvoTree)) return;
        EvoTree tree = (EvoTree) structure;
        printNode(tree.root);
    }

    private void printNode(EvoTree.TreeNode root) {
        int maxLevel = maxLevel(root);
        printNodeInternal(Collections.singletonList(root), 1, maxLevel);
    }

    private void printNodeInternal(List<EvoTree.TreeNode> nodes, int level, int maxLevel) {
        if (nodes.isEmpty() || isAllElementsNull(nodes)) return;

        int floor = maxLevel - level;
        int edgeLines = (int) Math.pow(2, (Math.max(floor - 1, 0)));
        int firstSpaces = (int) Math.pow(2, (floor)) - 1;
        int betweenSpaces = (int) Math.pow(2, (floor + 1)) - 1;

        printSpaces(firstSpaces);

        List<EvoTree.TreeNode> newNodes = new ArrayList<>();
        for (EvoTree.TreeNode node : nodes) {
            if (node != null) {
                System.out.print(node.val);
                newNodes.add(node.left);
                newNodes.add(node.right);
            } else {
                newNodes.add(null);
                newNodes.add(null);
                System.out.print(" ");
            }
            printSpaces(betweenSpaces);
        }
        System.out.println("");

        for (int i = 1; i <= edgeLines; i++) {
            for (int j = 0; j < nodes.size(); j++) {
                printSpaces(firstSpaces - i);
                if (nodes.get(j) == null) {
                    printSpaces(edgeLines * 2 + i + 1);
                    continue;
                }

                if (nodes.get(j).left != null) System.out.print("/");
                else printSpaces(1);

                printSpaces(i * 2 - 1);

                if (nodes.get(j).right != null) System.out.print("\\");
                else printSpaces(1);

                printSpaces(firstSpaces - i + betweenSpaces);
            }
            System.out.println("");
        }

        printNodeInternal(newNodes, level + 1, maxLevel);
    }

    private void printSpaces(int count) {
        for (int i = 0; i < count; i++) System.out.print(" ");
    }

    private int maxLevel(EvoTree.TreeNode node) {
        if (node == null) return 0;
        return Math.max(maxLevel(node.left), maxLevel(node.right)) + 1;
    }

    private boolean isAllElementsNull(List list) {
        for (Object object : list) {
            if (object != null) return false;
        }
        return true;
    }
}
