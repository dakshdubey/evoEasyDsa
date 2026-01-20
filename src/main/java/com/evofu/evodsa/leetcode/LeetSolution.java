/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.leetcode;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a solution to a LeetCode-style problem.
 */
public class LeetSolution {
    private final Object result;
    private final List<String> steps = new ArrayList<>();

    public LeetSolution(Object result) {
        this.result = result;
    }

    public Object getResult() {
        return result;
    }

    public void addStep(String step) {
        steps.add(step);
    }

    public List<String> getSteps() {
        return steps;
    }

    @Override
    public String toString() {
        return "Result: " + result;
    }
}
