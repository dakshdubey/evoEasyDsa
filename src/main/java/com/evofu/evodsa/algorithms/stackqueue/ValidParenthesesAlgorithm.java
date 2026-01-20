/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.stackqueue;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.Stack;

/**
 * Valid Parentheses implementation using a Stack.
 */
public class ValidParenthesesAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        String s = (String) inputs[0];
        Stack<Character> stack = new Stack<>();
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Initialize empty stack");

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
                solution.addStep("Step: Push " + c);
            } else {
                if (stack.isEmpty()) return new LeetSolution(false);
                char top = stack.pop();
                solution.addStep("Step: Pop " + top + " to match " + c);
                if ((c == ')' && top != '(') || (c == ']' && top != '[') || (c == '}' && top != '{')) {
                    return new LeetSolution(false);
                }
            }
        }
        
        boolean result = stack.isEmpty();
        solution.addStep("Final: Stack is " + (result ? "empty" : "not empty") + " -> Result: " + result);
        return new LeetSolution(result);
    }
}
