package edu.cpp.cs2400.project3.graph;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdjacencyListDirectedGraphTest {
    @Test
    void linkedStoragePreservesDirectedGraphOperationsAndCounts() {
        GraphInterface<Integer> graph = new AdjacencyListDirectedGraph<>();

        assertTrue(graph.addVertex(1));
        assertTrue(graph.addVertex(2));
        assertTrue(graph.addVertex(3));
        assertFalse(graph.addVertex(2));
        assertTrue(graph.addEdge(1, 2));
        assertFalse(graph.addEdge(1, 2));
        assertFalse(graph.addEdge(1, 1));
        assertFalse(graph.addEdge(1, 4));
        assertTrue(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(2, 1));
        assertEquals(3, graph.getNumberOfVertices());
        assertEquals(1, graph.getNumberOfEdges());

        graph.clear();

        assertTrue(graph.isEmpty());
        assertEquals(0, graph.getNumberOfVertices());
        assertEquals(0, graph.getNumberOfEdges());
        assertTrue(graph.addVertex(4));
    }
}
