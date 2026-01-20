/**
 * EvoEasyDSA - Data Structures & Algorithms Made Human.
 * Created by Daksha Dubey (c) 2026.
 * All rights reserved.
 */

package com.evofu.evodsa.structures;

import java.util.*;

/**
 * Enhanced Graph structure for EvoEasyDSA.
 */
public class EvoGraph {
    private final Map<Object, List<Object>> adjList = new HashMap<>();

    public void addEdge(Object source, Object destination) {
        adjList.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
        adjList.computeIfAbsent(destination, k -> new ArrayList<>()).add(source); // Undirected by default
    }

    public Map<Object, List<Object>> getAdjList() {
        return adjList;
    }

    /**
     * Parses a string definition like "1-2, 2-3, 3-1"
     */
    public static EvoGraph parse(String definition) {
        EvoGraph graph = new EvoGraph();
        String[] edges = definition.split(",");
        for (String edge : edges) {
            String[] nodes = edge.trim().split("-");
            if (nodes.length == 2) {
                graph.addEdge(nodes[0].trim(), nodes[1].trim());
            }
        }
        return graph;
    }

    @Override
    public String toString() {
        return adjList.toString();
    }
}
