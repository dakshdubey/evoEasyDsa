/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.graph;

import com.evofu.evodsa.leetcode.LeetSolution;
import java.util.LinkedList;
import java.util.Queue;

/**
 * BFS on Grid for Number of Islands.
 */
public class NumberOfIslandsAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        char[][] grid = (char[][]) inputs[0];
        if (grid == null || grid.length == 0) return new LeetSolution(0);

        int rows = grid.length;
        int cols = grid[0].length;
        int count = 0;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting grid exploration for islands...");

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    solution.addStep("Found new island at (" + r + "," + c + "). Total islands: " + count);
                    bfs(grid, r, c);
                }
            }
        }

        solution.addStep("Exploration complete. Total islands: " + count);
        return new LeetSolution(count);
    }

    private void bfs(char[][] grid, int r, int c) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{r, c});
        grid[r][c] = '0'; // Mark as visited

        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int[] d : dirs) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    queue.add(new int[]{nr, nc});
                }
            }
        }
    }
}
