/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Binary Search implementation.
 */
public class BinarySearchAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int target = (int) inputs[1];

        int left = 0;
        int right = nums.length - 1;

        LeetSolution solution = new LeetSolution(-1);
        solution.addStep("Step 1: Initialize left=0, right=" + right);

        while (left <= right) {
            int mid = left + (right - left) / 2;
            solution.addStep("Step: mid=" + mid + ", val=" + nums[mid]);

            if (nums[mid] == target) {
                solution.addStep("Result: Found at index " + mid);
                return new LeetSolution(mid);
            }
            if (nums[mid] < target) {
                left = mid + 1;
                solution.addStep("Step: Search right half");
            } else {
                right = mid - 1;
                solution.addStep("Step: Search left half");
            }
        }

        solution.addStep("Result: Not found");
        return new LeetSolution(-1);
    }
}
