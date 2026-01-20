/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.array;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Merge Intervals implementation.
 */
public class MergeIntervalsAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        int[][] intervals = (int[][]) inputs[0];
        if (intervals.length <= 1) return new LeetSolution(intervals);

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();
        int[] currentInterval = intervals[0];
        result.add(currentInterval);

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Sort intervals by start time");
        solution.addStep("Step 2: Initialize with first interval: [" + currentInterval[0] + "," + currentInterval[1] + "]");

        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];

            if (currentEnd >= nextStart) {
                currentInterval[1] = Math.max(currentEnd, nextEnd);
                solution.addStep("Step: Merged into [" + currentInterval[0] + "," + currentInterval[1] + "]");
            } else {
                currentInterval = interval;
                result.add(currentInterval);
                solution.addStep("Step: Added new interval [" + currentInterval[0] + "," + currentInterval[1] + "]");
            }
        }

        return new LeetSolution(result.toArray(new int[result.size()][]));
    }
}
