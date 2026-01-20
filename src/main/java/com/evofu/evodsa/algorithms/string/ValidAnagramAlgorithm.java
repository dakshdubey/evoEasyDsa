/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.string;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.Arrays;

/**
 * Valid Anagram solution.
 */
public class ValidAnagramAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        String s = (String) inputs[0];
        String t = (String) inputs[1];

        if (s.length() != t.length()) return new LeetSolution(false);

        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        boolean result = Arrays.equals(sChars, tChars);
        
        LeetSolution solution = new LeetSolution(result);
        solution.addStep("Comparing '" + s + "' and '" + t + "' after sorting...");
        solution.addStep("Result: " + result);
        
        return solution;
    }
}
