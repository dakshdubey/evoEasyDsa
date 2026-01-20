/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.HashMap;
import java.util.Map;

/**
 * Implementation of the Two Sum problem.
 */
public class TwoSumAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int target = (int) inputs[1];

        LeetSolution solution = new LeetSolution(null);
        Map<Integer, Integer> map = new HashMap<>();
        
        solution.addStep("Step 1: Initialize empty hash map");
        
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int complement = target - num;
            
            solution.addStep("Step " + (i * 3 + 2) + ": At index " + i + " -> value = " + num);
            solution.addStep("Step " + (i * 3 + 3) + ": Complement = " + complement);
            
            if (map.containsKey(complement)) {
                int[] result = new int[]{map.get(complement), i};
                solution.addStep("Step " + (i * 3 + 4) + ": Found -> return [" + result[0] + "," + result[1] + "]");
                return new LeetSolution(result);
            }
            
            solution.addStep("Step " + (i * 3 + 4) + ": Not found -> store " + num + " -> " + i);
            map.put(num, i);
        }
        
        return new LeetSolution(new int[0]);
    }
}
