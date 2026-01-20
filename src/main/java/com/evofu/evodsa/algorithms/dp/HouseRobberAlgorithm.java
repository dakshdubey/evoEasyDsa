/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.dp;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * House Robber (Maximum Sum of Non-Adjacent Elements).
 */
public class HouseRobberAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        if (nums == null || nums.length == 0) return new LeetSolution(0);
        if (nums.length == 1) return new LeetSolution(nums[0]);

        int prev2 = 0;
        int prev1 = nums[0];

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting House Robber DP strategy...");

        for (int i = 1; i < nums.length; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
            solution.addStep("At house " + i + " (val=" + nums[i] + "), max loot so far: " + prev1);
        }

        return new LeetSolution(prev1);
    }
}
