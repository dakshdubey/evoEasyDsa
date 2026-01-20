/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.dp;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.Arrays;

/**
 * Dynamic Programming solution for Coin Change.
 */
public class CoinChangeAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] coins = (int[]) inputs[0];
        int amount = (int) inputs[1];

        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Initialize DP table of size " + (amount + 1));

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
            solution.addStep("Step: dp[" + i + "] = " + (dp[i] > amount ? "-1" : dp[i]));
        }

        int result = dp[amount] > amount ? -1 : dp[amount];
        solution.addStep("Final: Min coins for amount " + amount + " is " + result);
        return new LeetSolution(result);
    }
}
