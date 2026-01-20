/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.core;

import com.evofu.evodsa.exception.EasyDSAException;
import com.evofu.evodsa.leetcode.LeetSolution;
import java.lang.reflect.InvocationTargetException;

/**
 * Engine for solving LeetCode-style problems.
 */
public class SolveEngine {
    private static final SolveEngine INSTANCE = new SolveEngine();

    private SolveEngine() {}

    public static SolveEngine getInstance() {
        return INSTANCE;
    }

    public LeetSolution solve(String problem, Object... inputs) {
        Class<?> algoClass = ProblemRegistry.getInstance().get(problem);
        try {
            // In production, we'd avoid reflection in hot paths by caching instances or using a factory.
            // For now, let's assume a simple instantiation or a static 'execute' method.
            Object algo = algoClass.getDeclaredConstructor().newInstance();
            return (LeetSolution) algoClass.getMethod("solve", Object[].class).invoke(algo, (Object) inputs);
        } catch (Exception e) {
            throw new EasyDSAException("Error executing solution for " + problem, e);
        }
    }

    public void explainSolve(String problem, Object... inputs) {
        LeetSolution solution = solve(problem, inputs);
        solution.getSteps().forEach(System.out::println);
    }
}
