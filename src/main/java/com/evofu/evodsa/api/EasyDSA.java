/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.api;

import com.evofu.evodsa.core.*;
import com.evofu.evodsa.leetcode.LeetSolution;
import com.evofu.evodsa.structures.*;
import com.evofu.evodsa.visualize.*;
import com.evofu.evodsa.util.InputValidator;
import com.evofu.evodsa.util.CommandNormalizer;

import java.util.Arrays;
import java.util.List;

/**
 * Main facade for EvoEasyDSA SDK.
 * Provides a human-friendly API to solve DSA problems and explore algorithms.
 */
public final class EasyDSA {

    private EasyDSA() {
        // Prevent instantiation
    }

    /**
     * Executes a human-language command.
     */
    public static Object doThis(String command, Object... inputs) {
        InputValidator.validateNotNull(command, "command");
        return ExecutionEngine.getInstance().execute(CommandNormalizer.normalize(command), inputs);
    }

    /**
     * Automatically selects the best algorithm/data structure for the given task and inputs.
     */
    public static Object auto(String command, Object... inputs) {
        InputValidator.validateNotNull(command, "command");
        return AutoSelector.getInstance().selectAndExecute(CommandNormalizer.normalize(command), inputs);
    }

    /**
     * Explains the algorithm step-by-step for educational purposes.
     */
    public static void explain(String algorithm, Object... inputs) {
        InputValidator.validateNotNull(algorithm, "algorithm");
        ExecutionEngine.getInstance().explain(CommandNormalizer.normalize(algorithm), inputs);
    }

    /**
     * Visualizes a data structure in ASCII format.
     */
    public static void show(Object structure) {
        InputValidator.validateNotNull(structure, "structure");
        VisualizerFactory.getVisualizer(structure).visualize(structure);
    }

    /**
     * Creates a list from the given values.
     */
    public static List<Object> list(Object... values) {
        return Arrays.asList(values);
    }

    /**
     * Creates an EvoTree from the given values (level-order traversal).
     */
    public static EvoTree tree(Object... values) {
        return EvoTree.fromArray(values);
    }

    /**
     * Creates an EvoGraph from a definition string.
     */
    public static EvoGraph graph(String definition) {
        InputValidator.validateNotNull(definition, "definition");
        return EvoGraph.parse(definition);
    }

    /**
     * Solves a LeetCode-style problem by name.
     */
    public static LeetSolution solve(String leetCodeStyleProblem, Object... inputs) {
        InputValidator.validateNotNull(leetCodeStyleProblem, "leetCodeStyleProblem");
        return SolveEngine.getInstance().solve(CommandNormalizer.normalize(leetCodeStyleProblem), inputs);
    }

    /**
     * Explains the solution to a LeetCode-style problem step-by-step.
     */
    public static void explainSolve(String leetCodeStyleProblem, Object... inputs) {
        InputValidator.validateNotNull(leetCodeStyleProblem, "leetCodeStyleProblem");
        SolveEngine.getInstance().explainSolve(CommandNormalizer.normalize(leetCodeStyleProblem), inputs);
    }
}
