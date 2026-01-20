/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa;

import com.evofu.evodsa.api.EasyDSA;
import com.evofu.evodsa.leetcode.LeetSolution;

/**
 * Dedicated showcase for complex and varied LeetCode problems solved with EvoEasyDSA.
 */
public class LeetCodeShowcase {
    public static void main(String[] args) {
        System.out.println(" EvoEasyDSA: The LeetCode Showcase \n");

        // 1. Graph Variety: Topological Sort (Course Schedule)
        System.out.println("--- [Graph] Course Schedule ---");
        int[][] prerequisites = {{1, 0}, {0, 1}}; // Cycle!
        LeetSolution solGraph = EasyDSA.solve("course schedule", 2, prerequisites);
        System.out.println("Can finish courses: " + solGraph.getResult());
        
        // 2. Dynamic Programming: Climbing Stairs
        System.out.println("\n--- [DP] Climbing Stairs (5 stairs) ---");
        LeetSolution solDP = EasyDSA.solve("climbing stairs", 5);
        System.out.println("Ways to climb: " + solDP.getResult());

        // 3. String/Hash Variety: Valid Anagram
        System.out.println("\n--- [String] Valid Anagram ---");
        LeetSolution solAnagram = EasyDSA.solve("valid anagram", "anagram", "nagaram");
        System.out.println("Is anagram? " + solAnagram.getResult());

        // 4. Array Variety: 3Sum
        System.out.println("\n--- [Array] 3Sum ---");
        int[] nums3Sum = {-1, 0, 1, 2, -1, -4};
        LeetSolution sol3Sum = EasyDSA.solve("3sum", nums3Sum);
        System.out.println("Triplets: " + sol3Sum.getResult());

        // 5. String Variety: Longest Palindromic Substring
        System.out.println("\n--- [String] Longest Palindrome ---");
        LeetSolution solPalin = EasyDSA.solve("longest palindrome", "babad");
        System.out.println("Result: " + solPalin.getResult());

        // 6. Backtracking: N-Queens (Visualizing logic)
        System.out.println("\n--- [Backtracking] N-Queens (N=4) ---");
        EasyDSA.explainSolve("n queens", 4);

        System.out.println("\n Showcase Complete. Any LeetCode problem is now an EvoEasyDSA one-liner.");
    }
}
