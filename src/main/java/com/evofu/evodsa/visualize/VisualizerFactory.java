/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.visualize;

import com.evofu.evodsa.structures.EvoTree;
import com.evofu.evodsa.exception.EasyDSAException;

/**
 * Factory to retrieve appropriate visualizers for different data structures.
 */
public class VisualizerFactory {
    public static Visualizer getVisualizer(Object structure) {
        if (structure instanceof EvoTree) {
            return new TreeVisualizer();
        } else if (structure instanceof Object[] || structure instanceof int[]) {
            return new ArrayVisualizer();
        }
        // Add more visualizers as needed
        throw new EasyDSAException("No visualizer found for: " + structure.getClass().getName());
    }
}
