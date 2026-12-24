package edu.cpp.cs2400.project3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.cpp.cs2400.project3.adt.QueueInterface;
import edu.cpp.cs2400.project3.app.ProjectGraphFactory;
import edu.cpp.cs2400.project3.graph.AdjacencyListDirectedGraph;
import edu.cpp.cs2400.project3.graph.GraphInterface;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/** Visible tests for the published Project 3 requirements. */
@Timeout(3)
class PublicGraphTraversalTest {
    private static final List<String> EXPECTED_BFS =
            List.of("A", "B", "D", "E", "G", "F", "H", "C", "I");
    private static final List<String> EXPECTED_DFS =
            List.of("A", "B", "E", "F", "C", "H", "I", "D", "G");

    @Test
    void assignmentFactoryBuildsAllVerticesAndEdges() {
        GraphInterface<String> graph = ProjectGraphFactory.buildAssignmentGraph();

        assertEquals(9, graph.getNumberOfVertices(), "The assignment graph has vertices A-I");
        assertEquals(13, graph.getNumberOfEdges(), "The assignment graph has 13 directed edges");

        String[][] edges = {
            {"A", "B"}, {"A", "D"}, {"A", "E"}, {"B", "E"},
            {"D", "G"}, {"E", "F"}, {"E", "H"}, {"G", "H"},
            {"F", "C"}, {"F", "H"}, {"H", "I"}, {"C", "B"},
            {"I", "F"}
        };
        for (String[] edge : edges) {
            assertTrue(graph.hasEdge(edge[0], edge[1]),
                    () -> "Missing directed edge " + edge[0] + " -> " + edge[1]);
        }
    }

    @Test
    void assignmentFactoryReturnsFreshDirectedGraphs() {
        GraphInterface<String> first = ProjectGraphFactory.buildAssignmentGraph();
        GraphInterface<String> second = ProjectGraphFactory.buildAssignmentGraph();

        assertNotSame(first, second, "Each factory call must return a fresh graph");
        first.clear();
        assertEquals(9, second.getNumberOfVertices(), "Clearing one graph must not alter another");
        assertFalse(second.hasEdge("B", "A"), "The listed edge A -> B is directed");
    }

    @Test
    void breadthFirstOrderForAssignmentGraph() {
        GraphInterface<String> graph = ProjectGraphFactory.buildAssignmentGraph();
        assertEquals(EXPECTED_BFS, drain(graph.getBreadthFirstTraversal("A")));
    }

    @Test
    void breadthFirstPreservesNeighborInsertionOrder() {
        GraphInterface<String> graph = branchingGraph();
        assertEquals(List.of("S", "X", "Y", "Z", "W"),
                drain(graph.getBreadthFirstTraversal("S")));
    }

    @Test
    void depthFirstOrderForAssignmentGraph() {
        GraphInterface<String> graph = ProjectGraphFactory.buildAssignmentGraph();
        assertEquals(EXPECTED_DFS, drain(graph.getDepthFirstTraversal("A")));
    }

    @Test
    void depthFirstPreservesNeighborInsertionOrder() {
        GraphInterface<String> graph = branchingGraph();
        assertEquals(List.of("S", "X", "Z", "W", "Y"),
                drain(graph.getDepthFirstTraversal("S")));
    }

    @Test
    void breadthFirstTreeContainsExactlyTheTraversalTreeEdges() {
        GraphInterface<String> tree =
                ProjectGraphFactory.buildAssignmentGraph().getBreadthFirstTree("A");

        assertTreeSize(tree);
        assertEdges(tree,
                new String[][] {{"A", "B"}, {"A", "D"}, {"A", "E"}, {"D", "G"},
                        {"E", "F"}, {"E", "H"}, {"F", "C"}, {"H", "I"}});
        assertFalse(tree.hasEdge("B", "E"), "A non-discovery graph edge is not in the BFS tree");
    }

    @Test
    void breadthFirstTreeReproducesTheBreadthFirstSequence() {
        GraphInterface<String> tree =
                ProjectGraphFactory.buildAssignmentGraph().getBreadthFirstTree("A");
        assertEquals(EXPECTED_BFS, drain(tree.getBreadthFirstTraversal("A")));
    }

    @Test
    void depthFirstTreeContainsExactlyTheTraversalTreeEdges() {
        GraphInterface<String> tree =
                ProjectGraphFactory.buildAssignmentGraph().getDepthFirstTree("A");

        assertTreeSize(tree);
        assertEdges(tree,
                new String[][] {{"A", "B"}, {"B", "E"}, {"E", "F"}, {"F", "C"},
                        {"F", "H"}, {"H", "I"}, {"A", "D"}, {"D", "G"}});
        assertFalse(tree.hasEdge("A", "E"), "A non-discovery graph edge is not in the DFS tree");
    }

    @Test
    void depthFirstTreeReproducesTheDepthFirstSequence() {
        GraphInterface<String> tree =
                ProjectGraphFactory.buildAssignmentGraph().getDepthFirstTree("A");
        assertEquals(EXPECTED_DFS, drain(tree.getDepthFirstTraversal("A")));
    }

    private static GraphInterface<String> branchingGraph() {
        GraphInterface<String> graph = new AdjacencyListDirectedGraph<>();
        for (String label : List.of("S", "X", "Y", "Z", "W")) {
            graph.addVertex(label);
        }
        graph.addEdge("S", "X");
        graph.addEdge("S", "Y");
        graph.addEdge("X", "Z");
        graph.addEdge("Y", "W");
        graph.addEdge("Z", "W");
        return graph;
    }

    private static void assertTreeSize(GraphInterface<String> tree) {
        assertEquals(9, tree.getNumberOfVertices());
        assertEquals(8, tree.getNumberOfEdges(), "A nine-vertex traversal tree has eight edges");
    }

    private static void assertEdges(GraphInterface<String> graph, String[][] edges) {
        for (String[] edge : edges) {
            assertTrue(graph.hasEdge(edge[0], edge[1]),
                    () -> "Missing discovery edge " + edge[0] + " -> " + edge[1]);
        }
    }

    private static <T> List<T> drain(QueueInterface<T> queue) {
        List<T> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.dequeue());
        }
        return result;
    }
}
