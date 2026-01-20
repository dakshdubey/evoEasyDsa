/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.graph;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.*;

/**
 * Course Schedule implementation (Topological Sort / Cycle Detection).
 */
public class CourseScheduleAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int numCourses = (int) inputs[0];
        int[][] prerequisites = (int[][]) inputs[1];

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] pre : prerequisites) adj.get(pre[1]).add(pre[0]);

        int[] indegree = new int[numCourses];
        for (int[] pre : prerequisites) indegree[pre[0]]++;

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) queue.add(i);
        }

        int count = 0;
        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting topological sort for " + numCourses + " courses...");

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            count++;
            solution.addStep("Completing course: " + curr);
            for (int next : adj.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) queue.add(next);
            }
        }

        boolean result = count == numCourses;
        solution.addStep("Conclusion: " + (result ? "All courses can be finished." : "Cycle detected, cannot finish all courses."));
        return new LeetSolution(result);
    }
}
