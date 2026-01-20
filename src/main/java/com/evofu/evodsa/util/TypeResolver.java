/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.util;

/**
 * Resolves types for execution.
 */
public class TypeResolver {
    public static Class<?> resolve(Object input) {
        if (input == null) return null;
        return input.getClass();
    }
    
    public static boolean isArray(Object input) {
        return input != null && input.getClass().isArray();
    }
}
