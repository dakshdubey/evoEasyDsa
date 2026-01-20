/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.greedy;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Jump Game implementation.
 */
public class JumpGameAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int reachable = 0;
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting Jump Game logic...");

        for (int i = 0; i < nums.length; i++) {
            if (i > reachable) {
                solution.addStep("Cannot reach index " + i + ". Current reachable: " + reachable);
                return new LeetSolution(false);
            }
            reachable = Math.max(reachable, i + nums[i]);
            solution.addStep("At index " + i + ", updated max reachable to " + reachable);
            if (reachable >= nums.length - 1) {
                solution.addStep("Target reached!");
                return new LeetSolution(true);
            }
        }

        return new LeetSolution(true);
    }
}
