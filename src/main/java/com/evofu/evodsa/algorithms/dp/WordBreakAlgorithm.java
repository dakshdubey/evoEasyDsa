/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.dp;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.*;

/**
 * Word Break implementation.
 */
public class WordBreakAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        String s = (String) inputs[0];
        List<String> wordDict = (List<String>) inputs[1];
        Set<String> wordSet = new HashSet<>(wordDict);

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting Word Break DP check for: " + s);

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    dp[i] = true;
                    solution.addStep("Found valid break at index " + i + ": '" + s.substring(0, i) + "'");
                    break;
                }
            }
        }

        boolean result = dp[s.length()];
        solution.addStep("Conclusion: String " + (result ? "can" : "cannot") + " be segmented.");
        return new LeetSolution(result);
    }
}
