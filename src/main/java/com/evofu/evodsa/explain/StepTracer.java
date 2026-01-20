/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.explain;

import java.util.ArrayList;
import java.util.List;

/**
 * Captures steps during algorithm execution for explanation.
 */
public class StepTracer {
    private final List<String> steps = new ArrayList<>();

    public void trace(String step) {
        steps.add(step);
    }

    public void trace(String format, Object... args) {
        steps.add(String.format(format, args));
    }

    public List<String> getSteps() {
        return new ArrayList<>(steps);
    }

    public void clear() {
        steps.clear();
    }
}
