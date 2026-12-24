package edu.cpp.cs2400.project3.app;

import edu.cpp.cs2400.project3.graph.AdjacencyListDirectedGraph;
import edu.cpp.cs2400.project3.graph.GraphInterface;

/** Builds the directed graph specified in Project 3. */
public final class ProjectGraphFactory {
    private ProjectGraphFactory() {
    }

    /**
     * Creates a fresh graph containing vertices A-I and the directed edges in
     * PROJECT.md, in exactly the listed insertion order.
     *
     * @return a new assignment graph
     */
    public static GraphInterface<String> buildAssignmentGraph() {
        GraphInterface<String> graph = new AdjacencyListDirectedGraph<>();

        // TODO: Add vertices A through I.
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");
        graph.addVertex("E");
        graph.addVertex("F");
        graph.addVertex("G");
        graph.addVertex("H");
        graph.addVertex("I");
        // TODO: Add every directed edge in the order printed in PROJECT.md.
        graph.addEdge("A", "B");
        graph.addEdge("A", "D");
        graph.addEdge("A", "E");
        graph.addEdge("B", "E");
        graph.addEdge("D", "G");
        graph.addEdge("E", "F");
        graph.addEdge("E", "H");
        graph.addEdge("G", "H");
        graph.addEdge("F", "C");
        graph.addEdge("F", "H");
        graph.addEdge("H", "I");
        graph.addEdge("C", "B");
        graph.addEdge("I", "F");
        
        return graph;
    }
}
