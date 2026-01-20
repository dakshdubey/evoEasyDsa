/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.core;

import com.evofu.evodsa.exception.EasyDSAException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Registry for mapping problem names to their algorithmic implementations.
 */
public class ProblemRegistry {
    private static final ProblemRegistry INSTANCE = new ProblemRegistry();
    private final Map<String, Class<?>> registry = new ConcurrentHashMap<>();

    private ProblemRegistry() {
        // Phase 1 Mappings
        register("two sum", com.evofu.evodsa.algorithms.array.TwoSumAlgorithm.class);
        register("max subarray", com.evofu.evodsa.algorithms.array.MaxSubarrayAlgorithm.class);
        register("reverse linked list", com.evofu.evodsa.algorithms.linkedlist.ReverseListAlgorithm.class);
        register("valid parentheses", com.evofu.evodsa.algorithms.stackqueue.ValidParenthesesAlgorithm.class);
        register("merge intervals", com.evofu.evodsa.algorithms.array.MergeIntervalsAlgorithm.class);
        register("kth largest", com.evofu.evodsa.algorithms.heap.KthLargestAlgorithm.class);
        register("binary search", com.evofu.evodsa.algorithms.array.BinarySearchAlgorithm.class);

        // Phase 2 & 3 Mappings
        register("number of islands", com.evofu.evodsa.algorithms.graph.NumberOfIslandsAlgorithm.class);
        register("coin change", com.evofu.evodsa.algorithms.dp.CoinChangeAlgorithm.class);
        register("n queens", com.evofu.evodsa.algorithms.backtracking.NQueensAlgorithm.class);
        register("single number", com.evofu.evodsa.algorithms.bit.SingleNumberAlgorithm.class);
        register("jump game", com.evofu.evodsa.algorithms.greedy.JumpGameAlgorithm.class);
        register("longest substring", com.evofu.evodsa.algorithms.string.LongestSubstringAlgorithm.class);
        register("level order traversal", com.evofu.evodsa.algorithms.tree.LevelOrderTraversalAlgorithm.class);
        register("detect cycle", com.evofu.evodsa.algorithms.linkedlist.DetectCycleAlgorithm.class);
        register("lowest common ancestor", com.evofu.evodsa.algorithms.tree.LowestCommonAncestorAlgorithm.class);
        register("house robber", com.evofu.evodsa.algorithms.dp.HouseRobberAlgorithm.class);
        register("word break", com.evofu.evodsa.algorithms.dp.WordBreakAlgorithm.class);
        register("longest increasing subsequence", com.evofu.evodsa.algorithms.dp.LISAlgorithm.class);
        register("course schedule", com.evofu.evodsa.algorithms.graph.CourseScheduleAlgorithm.class);
        register("climbing stairs", com.evofu.evodsa.algorithms.dp.ClimbingStairsAlgorithm.class);
        register("valid anagram", com.evofu.evodsa.algorithms.string.ValidAnagramAlgorithm.class);
        register("3sum", com.evofu.evodsa.algorithms.array.ThreeSumAlgorithm.class);
        register("longest palindrome", com.evofu.evodsa.algorithms.string.LongestPalindromeAlgorithm.class);
        register("container with most water", com.evofu.evodsa.algorithms.array.ContainerWithMostWaterAlgorithm.class);
    }

    public static ProblemRegistry getInstance() {
        return INSTANCE;
    }

    public void register(String problemName, Class<?> algorithmClass) {
        registry.put(com.evofu.evodsa.util.CommandNormalizer.normalize(problemName), algorithmClass);
    }

    public Class<?> get(String problemName) {
        String normalized = com.evofu.evodsa.util.CommandNormalizer.normalize(problemName);
        Class<?> clazz = registry.get(normalized);
        if (clazz == null) {
            throw new EasyDSAException("Problem not found in registry: " + problemName);
        }
        return clazz;
    }
}
