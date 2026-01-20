/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.util;

import com.evofu.evodsa.exception.EasyDSAException;

/**
 * Validates inputs for algorithms.
 */
public class InputValidator {
    public static void validateNotNull(Object input, String name) {
        if (input == null) {
            throw new EasyDSAException("Input '" + name + "' cannot be null.");
        }
    }

    public static void validateNotEmpty(Object[] arr, String name) {
        if (arr == null || arr.length == 0) {
            throw new EasyDSAException("Array '" + name + "' cannot be empty.");
        }
    }

    public static void validateRange(int val, int min, int max, String name) {
        if (val < min || val > max) {
            throw new EasyDSAException(name + " must be between " + min + " and " + max);
        }
    }
}
