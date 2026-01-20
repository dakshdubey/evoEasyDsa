/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.heap;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.PriorityQueue;

/**
 * Kth Largest Element implementation using a Min-Heap.
 */
public class KthLargestAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[] nums = (int[]) inputs[0];
        int k = (int) inputs[1];

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Initialize Min-Heap of size " + k);

        for (int num : nums) {
            minHeap.add(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
            solution.addStep("Step: Heap state -> " + minHeap);
        }

        int result = minHeap.peek();
        solution.addStep("Final: Kth largest found -> " + result);
        return new LeetSolution(result);
    }
}
