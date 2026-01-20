/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.string;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.HashSet;
import java.util.Set;

/**
 * Longest Substring Without Repeating Characters.
 */
public class LongestSubstringAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        String s = (String) inputs[0];
        int n = s.length();
        int res = 0;
        int left = 0, right = 0;
        Set<Character> set = new HashSet<>();

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting sliding window on string: " + s);

        while (right < n) {
            char c = s.charAt(right);
            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            res = Math.max(res, right - left + 1);
            solution.addStep("Window: [" + left + "," + right + "] -> " + s.substring(left, right + 1) + ", Current Max: " + res);
            right++;
        }

        return new LeetSolution(res);
    }
}
