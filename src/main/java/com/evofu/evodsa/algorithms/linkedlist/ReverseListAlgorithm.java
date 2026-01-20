/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.algorithms.linkedlist;

import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.ListNode;

/**
 * Iterative reversal of a Linked List.
 */
public class ReverseListAlgorithm {
    public LeetSolution solve(Object[] inputs) {
        ListNode head = (ListNode) inputs[0];
        ListNode prev = null;
        ListNode curr = head;

        LeetSolution solution = new LeetSolution(null);
        solution.addStep("Step 1: Initialize prev=null, curr=head");

        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
            solution.addStep("Step: Reversed node with value " + prev.val);
        }

        solution.addStep("Final: List reversed.");
        return new LeetSolution(prev);
    }
}
