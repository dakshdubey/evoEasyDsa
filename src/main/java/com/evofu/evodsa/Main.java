/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa;

import com.evofu.evodsa.api.EasyDSA;
import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.EvoTree;

/**
 * Enhanced Example usage of EvoEasyDSA SDK covering all major categories.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== EvoEasyDSA Comprehensive Demo ===\n");

        // 1. String - Longest Substring
        System.out.println("--- [String] Longest Substring ---");
        String s = "abcabcbb";
        LeetSolution solStr = EasyDSA.solve("longest substring", s);
        System.out.println("Result: " + solStr.getResult());
        System.out.println();

        // 2. Tree - Level Order Traversal
        System.out.println("--- [Tree] Level Order Traversal ---");
        EvoTree tree = EasyDSA.tree(1, 2, 3, 4, 5, 6, 7);
        EasyDSA.show(tree);
        LeetSolution solTree = EasyDSA.solve("level order traversal", tree);
        System.out.println("Result: " + solTree.getResult());
        System.out.println();

        // 3. Greedy - Jump Game
        System.out.println("--- [Greedy] Jump Game ---");
        int[] numsJump = {2, 3, 1, 1, 4};
        LeetSolution solJump = EasyDSA.solve("jump game", numsJump);
        System.out.println("Can jump? " + solJump.getResult());
        System.out.println();

        // 4. Bit Manipulation - Single Number
        System.out.println("--- [Bit] Single Number ---");
        int[] numsBit = {4, 1, 2, 1, 2};
        LeetSolution solBit = EasyDSA.solve("single number", numsBit);
        System.out.println("Single number: " + solBit.getResult());
        System.out.println();

        // 5. Backtracking - N-Queens
        System.out.println("--- [Backtracking] N-Queens (N=4) ---");
        LeetSolution solQueens = EasyDSA.solve("n queens", 4);
        System.out.println("Number of solutions: " + ((java.util.List) solQueens.getResult()).size());
        
        System.out.println("\n=== Comprehensive Demo Complete ===");
    }
}
