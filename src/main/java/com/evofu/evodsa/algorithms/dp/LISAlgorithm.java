/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.dp;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.Arrays;

/**
 * Longest Increasing Subsequence (LIS).
 */
public class LISAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        if (nums == null || nums.length == 0) return new LeetSolution(0);

        int[] dp = new int[nums.length];
        Arrays.fill(dp, 1);
        int maxLen = 1;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting LIS DP exploration...");

        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            maxLen = Math.max(maxLen, dp[i]);
            solution.addStep("Index " + i + " (val=" + nums[i] + "), max LIS length ending here: " + dp[i]);
        }

        return new LeetSolution(maxLen);
    }
}
