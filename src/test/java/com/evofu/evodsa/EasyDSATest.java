/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa;

import com.evofu.evodsa.api.EasyDSA;
import com.evofu.evodsa.leetcode.LeetSolution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests to showcase SDK correctness and behavior for users/devs.
 */
public class EasyDSATest {

    @Test
    void testTwoSum() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        LeetSolution sol = EasyDSA.solve("two sum", nums, target);
        int[] res = (int[]) sol.getResult();
        assertArrayEquals(new int[]{0, 1}, res);
    }

    @Test
    void testValidParentheses() {
        assertTrue((Boolean) EasyDSA.solve("valid parentheses", "()[]{}").getResult());
        assertFalse((Boolean) EasyDSA.solve("valid parentheses", "([)]").getResult());
    }

    @Test
    void test3Sum() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        LeetSolution sol = EasyDSA.solve("3sum", nums);
        java.util.List<java.util.List<Integer>> result = (java.util.List) sol.getResult();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    void testLongestPalindrome() {
        String res = (String) EasyDSA.solve("longest palindrome", "babad").getResult();
        assertTrue(res.equals("bab") || res.equals("aba"));
    }

    @Test
    void testContainerWithMostWater() {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        assertEquals(49, (Integer) EasyDSA.solve("container with most water", height).getResult());
    }
}
