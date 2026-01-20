/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Implementation of Kadane's algorithm for Max Subarray.
 */
public class MaxSubarrayAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int maxSoFar = nums[0];
        int currentMax = nums[0];

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Initialize maxSoFar and currentMax with first element: " + nums[0]);

        for (int i = 1; i < nums.length; i++) {
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentMax);
            solution.addStep("Step " + (i + 1) + ": At index " + i + " -> value = " + nums[i] + ", currentMax = " + currentMax + ", maxSoFar = " + maxSoFar);
        }

        return new LeetSolution(maxSoFar);
    }
}
