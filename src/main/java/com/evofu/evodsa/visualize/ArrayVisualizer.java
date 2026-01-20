/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.visualize;

import java.util.Arrays;

/**
 * Visualizes arrays and lists in a clean ASCII format.
 */
public class ArrayVisualizer implements Visualizer {
    @Override
    public void visualize(Object structure) {
        if (structure instanceof Object[]) {
            System.out.println(Arrays.toString((Object[]) structure));
        } else if (structure instanceof int[]) {
            System.out.println(Arrays.toString((int[]) structure));
        } else {
            System.out.println(structure.toString());
        }
    }
}
