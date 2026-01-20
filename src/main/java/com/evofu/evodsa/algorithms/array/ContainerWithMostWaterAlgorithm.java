/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Container With Most Water using two pointers.
 */
public class ContainerWithMostWaterAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] height = (int[]) inputs[0];
        int maxArea = 0, left = 0, right = height.length - 1;
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Calculating water containment with two pointers...");

        while (left < right) {
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);
            solution.addStep("Window: [" + left + "," + right + "] -> currentArea: " + currentArea + ", maxArea: " + maxArea);
            
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return new LeetSolution(maxArea);
    }
}
