/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.string;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Longest Palindromic Substring using expansion around center.
 */
public class LongestPalindromeAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        String s = (String) inputs[0];
        if (s == null || s.length() < 1) return new LeetSolution("");
        
        int start = 0, end = 0;
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting expansion around center for string: " + s);

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
                solution.addStep("Found longer palindrome: " + s.substring(start, end + 1));
            }
        }
        return new LeetSolution(s.substring(start, end + 1));
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
}
