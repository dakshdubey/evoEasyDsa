/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.dp;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Climbing Stairs (Easy DP).
 */
public class ClimbingStairsAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int n = (int) inputs[0];
        if (n <= 2) return new LeetSolution(n);

        int a = 1, b = 2;
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Climbing " + n + " stairs...");

        for (int i = 3; i <= n; i++) {
            int curr = a + b;
            a = b;
            b = curr;
            solution.addStep("Steps for " + i + " stairs: " + b);
        }

        return new LeetSolution(b);
    }
}
