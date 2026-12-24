package edu.cpp.cs2400.project3;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import edu.cpp.cs2400.project3.adt.QueueInterface;
import edu.cpp.cs2400.project3.graph.AdjacencyListDirectedGraph;
import edu.cpp.cs2400.project3.graph.GraphInterface;
import java.util.ArrayList;
import java.util.List;

/**
 * Add at least eight meaningful JUnit tests for code your team writes.
 *
 * <p>Import {@code org.junit.jupiter.api.Test} and add your own {@code @Test}
 * methods. Cover BFS, iterative DFS, both traversal trees, and at least one
 * graph other than the assignment graph. Do not merely duplicate the public
 * tests.</p>
 */
@Timeout(3)
class GraphTraversalTest {
    // TODO: Add at least eight meaningful @Test methods.
    // Test 1
    @Test
    void breadthFirstHandlesCycle(){
        GraphInterface<Integer> graph = emptyGraph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        graph.addEdge(1, 2);
        graph.addEdge(2,3);
        graph.addEdge(3, 1);
        graph.addEdge(1, 4);

        assertEquals(List.of(1,2,4,3),
                     drain(graph.getBreadthFirstTraversal(1)));
    }
    // Test 2
    @Test
    void depthFirstHandlesCycle(){
        GraphInterface<Integer> graph = emptyGraph();

        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);

        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);
        graph.addEdge(1, 4);

        assertEquals(List.of(1,2,3,4),
                     drain(graph.getDepthFirstTraversal(1)));
    }
    //Test 3
    @Test
    void breadthFirstTreeHandlesConvergingPaths(){
        GraphInterface<String> graph = emptyGraph();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");

        GraphInterface<String> tree = graph.getBreadthFirstTree("A");

        assertEquals(4, tree.getNumberOfVertices());
        assertEquals(3, tree.getNumberOfEdges());

        assertTrue(tree.hasEdge("A", "B"));
        assertTrue(tree.hasEdge("A", "C"));
        assertTrue(tree.hasEdge("B", "D"));
        assertFalse(tree.hasEdge("C", "D"));

        assertEquals(List.of("A","B","C","D"),
                     drain(tree.getBreadthFirstTraversal("A")));
    }
    // Test 4
    @Test
    void depthFirstTreeHandlesConvergingPaths(){
        GraphInterface<String> graph = emptyGraph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");

        GraphInterface<String> tree = graph.getDepthFirstTree("A");
        assertEquals(4, tree.getNumberOfVertices());
        assertEquals(3, tree.getNumberOfEdges());

        assertTrue(tree.hasEdge("A", "B"));
        assertTrue(tree.hasEdge("A", "C"));
        assertTrue(tree.hasEdge("B", "D"));
        assertFalse(tree.hasEdge("C", "D"));
        

        assertEquals(List.of("A","B","D","C"),
                     drain(tree.getDepthFirstTraversal("A")));
    }
    // Test 5
    @Test 
    void TraversalExcludeDisconnectVertex(){
        GraphInterface<String> graph = emptyGraph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("B", "C");

        assertEquals(List.of("A","B","C"),
                     drain(graph.getBreadthFirstTraversal("A")));
        assertEquals(List.of("A","B","C"),
                     drain(graph.getDepthFirstTraversal("A")));
        GraphInterface<String> bfsTree = graph.getBreadthFirstTree("A");
        GraphInterface<String> dfsTree = graph.getDepthFirstTree("A");

        assertEquals(3, bfsTree.getNumberOfVertices());
        assertEquals(2, bfsTree.getNumberOfEdges());
        assertEquals(3, dfsTree.getNumberOfVertices());
        assertEquals(2, dfsTree.getNumberOfEdges());
        

        assertEquals(List.of("A","B","C"),
                     drain(bfsTree.getBreadthFirstTraversal("A")));
        assertEquals(List.of("A","B","C"),
                     drain(dfsTree.getDepthFirstTraversal("A")));
    }
    // Test 6
    @Test
    void repeatedTraversalsResetVisitedState(){
        GraphInterface<String> graph = emptyGraph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");

        assertEquals(List.of("A","B","C","D"),
                     drain(graph.getBreadthFirstTraversal("A")));
        assertEquals(List.of("A","B","C","D"),
                     drain(graph.getBreadthFirstTraversal("A")));
        assertEquals(List.of("A","B","D","C"),
                     drain(graph.getDepthFirstTraversal("A")));
        assertEquals(List.of("A","B","D","C"),
                     drain(graph.getDepthFirstTraversal("A")));
        assertEquals(List.of("B", "D"),
                     drain(graph.getBreadthFirstTraversal("B")));
        assertEquals(List.of("A","B","C","D"),
                     drain(graph.getBreadthFirstTraversal("A")));
    }
    // Test 7
    @Test 
    void traversalRejectInvalidOrigins(){
        GraphInterface<String> graph = emptyGraph();

        graph.addVertex("A");
        graph.addVertex("B");
        graph.addEdge("A", "B");

         assertThrows(IllegalArgumentException.class,
                     () -> graph.getBreadthFirstTraversal("Z"));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getDepthFirstTraversal("Z"));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getBreadthFirstTree("Z"));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getDepthFirstTree("Z"));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getBreadthFirstTraversal(null));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getDepthFirstTraversal(null));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getBreadthFirstTree(null));
         assertThrows(IllegalArgumentException.class,
                     () -> graph.getDepthFirstTree(null));
    }
    // Test 8 
    @Test
    void TraversaltreesPreserveOrginalGraph(){
        GraphInterface<String> graph = emptyGraph();
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");

        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "C");

        GraphInterface<String> bfsTree = graph.getBreadthFirstTree("A");
        GraphInterface<String> dfsTree = graph.getDepthFirstTree("A");

        assertNotSame(graph, bfsTree);
        assertNotSame(graph, dfsTree);
        assertNotSame(bfsTree,dfsTree);

        bfsTree.clear();
        dfsTree.clear();

        assertEquals(3, graph.getNumberOfVertices());
        assertEquals(3, graph.getNumberOfEdges());

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("A", "C"));
        assertTrue(graph.hasEdge("B", "C"));

        assertEquals(List.of("A","B","C"),
                     drain(graph.getBreadthFirstTraversal("A")));
        assertEquals(List.of("A","B","C"),
                     drain(graph.getDepthFirstTraversal("A")));
            }
    
    
    
    
    
    
    
    
    
    
    
    
        
    
        
        
        
        
        
        

    /** Helper you may use to compare a returned queue with a List. */
    static <T> List<T> drain(QueueInterface<T> queue) {
        List<T> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.dequeue());
        }
        return result;
    }

    /** Helper you may use to create a fresh graph in a test. */
    static <T> GraphInterface<T> emptyGraph() {
        return new AdjacencyListDirectedGraph<>();
    }
}
