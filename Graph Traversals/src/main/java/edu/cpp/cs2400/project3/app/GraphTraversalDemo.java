package edu.cpp.cs2400.project3.app;

import edu.cpp.cs2400.project3.adt.QueueInterface;
import edu.cpp.cs2400.project3.graph.GraphInterface;

/** Command-line demonstration for the required graph and traversals. */
public final class GraphTraversalDemo {
    private GraphTraversalDemo() {
    }

    /**
     * Builds the assignment graph and prints BFS, DFS, and both tree traversal
     * sequences beginning at A.
     */
    public static void main(String[] args) {
        // TODO: Build the assignment graph with ProjectGraphFactory.
        GraphInterface<String> graph = ProjectGraphFactory.buildAssignmentGraph();
        // TODO: Print the BFS and iterative DFS visit orders from A.
        printTraversal("BFS",graph.getBreadthFirstTraversal("A"));
        printTraversal("DFS",graph.getDepthFirstTraversal("A"));
        // TODO: Build both traversal trees and traverse each in the matching
        //       order to demonstrate that its sequence matches the graph traversal.
        GraphInterface<String> bfsTree = graph.getBreadthFirstTree("A");
        GraphInterface<String> dfsTree = graph.getDepthFirstTree("A");
        printTraversal("BFS Tree", bfsTree.getBreadthFirstTraversal("A"));
        printTraversal("DFS Tree", dfsTree.getDepthFirstTraversal("A"));
    }

    /** Converts a traversal queue into a readable arrow-separated sequence. */
    static <T> String formatTraversal(QueueInterface<T> traversal) {
        StringBuilder result = new StringBuilder();
        while (!traversal.isEmpty()) {
            if (result.length() > 0) {
                result.append(" -> ");
            }
            result.append(traversal.dequeue());
        }
        return result.toString();
    }

    /** Prints one label and a traversal sequence. */
    static <T> void printTraversal(String label, QueueInterface<T> traversal) {
        System.out.println(label + ": " + formatTraversal(traversal));
    }
}
