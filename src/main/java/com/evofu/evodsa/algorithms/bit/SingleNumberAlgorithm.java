/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.bit;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Single Number solution using XOR.
 */
public class SingleNumberAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int res = 0;
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting XOR reduction for single number...");

        for (int num : nums) {
            res ^= num;
            solution.addStep("Step: XORing " + num + " -> Current result: " + res);
        }

        solution.addStep("Final result (found single number): " + res);
        return new LeetSolution(res);
    }
}
