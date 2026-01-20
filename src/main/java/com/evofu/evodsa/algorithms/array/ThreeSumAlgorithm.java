/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.*;

/**
 * 3Sum implementation using sorting and two pointers.
 */
public class ThreeSumAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Sorted array for two-pointer search.");

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    solution.addStep("Found triplet: [" + nums[i] + "," + nums[left] + "," + nums[right] + "]");
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return new LeetSolution(result);
    }
}
