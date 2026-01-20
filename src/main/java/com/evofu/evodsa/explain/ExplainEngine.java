/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.explain;

import java.util.List;

/**
 * Engine to format and display explanations.
 */
public class ExplainEngine {
    private static final ExplainEngine INSTANCE = new ExplainEngine();

    private ExplainEngine() {}

    public static ExplainEngine getInstance() {
        return INSTANCE;
    }

    public void display(List<String> steps) {
        if (steps == null || steps.isEmpty()) {
            System.out.println("No steps recorded for this algorithm.");
            return;
        }
        System.out.println("--- Explanation ---");
        for (int i = 0; i < steps.size(); i++) {
            System.out.println((i + 1) + ". " + steps.get(i));
        }
        System.out.println("-------------------");
    }
}
