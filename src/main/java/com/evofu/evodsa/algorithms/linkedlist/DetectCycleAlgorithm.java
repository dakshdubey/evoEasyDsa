/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.linkedlist;

import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.ListNode;

/**
 * Detect Cycle in a Linked List using Floyd's Cycle-Finding Algorithm.
 */
public class DetectCycleAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        ListNode head = (ListNode) inputs[0];
        if (head == null) return new LeetSolution(false);

        ListNode slow = head;
        ListNode fast = head;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Starting cycle detection using slow and fast pointers...");

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            solution.addStep("Pointers moved. Slow at: " + (slow != null ? slow.val : "null") + ", Fast at: " + (fast != null ? fast.val : "null"));
            
            if (slow == fast) {
                solution.addStep("Slow and Fast pointers met! Cycle detected.");
                return new LeetSolution(true);
            }
        }

        solution.addStep("Fast pointer reached end. No cycle detected.");
        return new LeetSolution(false);
    }
}
