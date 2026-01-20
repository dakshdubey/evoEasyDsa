/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.util;

/**
 * Normalizes user commands (e.g., "Sort Array" -> "sort array").
 */
public class CommandNormalizer {
    public static String normalize(String command) {
        if (command == null) return "";
        return command.toLowerCase().trim().replaceAll("\\s+", " ");
    }
}
