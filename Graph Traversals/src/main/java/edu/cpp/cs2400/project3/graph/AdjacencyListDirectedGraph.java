package edu.cpp.cs2400.project3.graph;

import edu.cpp.cs2400.project3.adt.LinkedList;
import edu.cpp.cs2400.project3.adt.ListInterface;
import edu.cpp.cs2400.project3.adt.QueueInterface;
import edu.cpp.cs2400.project3.adt.LinkedQueue;
import edu.cpp.cs2400.project3.adt.LinkedStack;
import edu.cpp.cs2400.project3.adt.StackInterface;
import java.util.Iterator;

/**
 * A directed, unweighted graph backed by insertion-ordered adjacency lists.
 *
 * <p>The basic graph operations are complete. Project 3 requires you to
 * implement the four traversal methods without changing their signatures.</p>
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 */
public class AdjacencyListDirectedGraph<T> implements GraphInterface<T> {
    private final ListInterface<VertexInterface<T>> vertices;
    private int edgeCount;

    /** Creates an empty graph. */
    public AdjacencyListDirectedGraph() {
        vertices = new LinkedList<>();
        edgeCount = 0;
    }

    @Override
    public boolean addVertex(T vertexLabel) {
        if (vertexLabel == null) {
            throw new IllegalArgumentException("A vertex label cannot be null");
        }
        if (findVertex(vertexLabel) != null) {
            return false;
        }
        return vertices.add(new Vertex<>(vertexLabel));
    }

    @Override
    public boolean addEdge(T begin, T end) {
        VertexInterface<T> beginVertex = findVertex(begin);
        VertexInterface<T> endVertex = findVertex(end);
        if (beginVertex == null || endVertex == null) {
            return false;
        }
        boolean added = beginVertex.connect(endVertex);
        if (added) {
            edgeCount++;
        }
        return added;
    }

    @Override
    public boolean hasEdge(T begin, T end) {
        VertexInterface<T> beginVertex = findVertex(begin);
        VertexInterface<T> endVertex = findVertex(end);
        if (beginVertex == null || endVertex == null) {
            return false;
        }
        Iterator<VertexInterface<T>> neighbors = beginVertex.getNeighborIterator();
        while (neighbors.hasNext()) {
            if (endVertex.equals(neighbors.next())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    @Override
    public int getNumberOfVertices() {
        return vertices.getLength();
    }

    @Override
    public int getNumberOfEdges() {
        return edgeCount;
    }

    @Override
    public void clear() {
        vertices.clear();
        edgeCount = 0;
    }

    /** Clears traversal marks before every public traversal operation. */
    protected final void resetVertices() {
        Iterator<VertexInterface<T>> allVertices = vertices.getIterator();
        while (allVertices.hasNext()) {
            allVertices.next().unvisit();
        }
    }

    /** Returns the vertex for a valid origin or throws the required exception. */
    protected final VertexInterface<T> requireOrigin(T origin) {
        if (origin == null) {
            throw new IllegalArgumentException("Traversal origin cannot be null");
        }
        VertexInterface<T> originVertex = findVertex(origin);
        if (originVertex == null) {
            throw new IllegalArgumentException("Traversal origin is not in the graph: " + origin);
        }
        return originVertex;
    }

    private VertexInterface<T> findVertex(T label) {
        if (label == null) {
            return null;
        }
        Iterator<VertexInterface<T>> allVertices = vertices.getIterator();
        while (allVertices.hasNext()) {
            VertexInterface<T> vertex = allVertices.next();
            if (vertex.getLabel().equals(label)) {
                return vertex;
            }
        }
        return null;
    }

    @Override
    public QueueInterface<T> getBreadthFirstTraversal(T origin) {
        // TODO Task 1: Implement iterative breadth-first traversal using
        resetVertices();
        VertexInterface<T> originVertex = requireOrigin(origin);

        QueueInterface<T> traversalOrder = new LinkedQueue<>();
        QueueInterface<VertexInterface<T>> vertexQueue = new LinkedQueue<>();
        originVertex.visit();
        vertexQueue.enqueue(originVertex);

        while (!vertexQueue.isEmpty()){
            VertexInterface<T> frontVertex = vertexQueue.dequeue();
            traversalOrder.enqueue(frontVertex.getLabel());
            Iterator<VertexInterface<T>> neighbors = frontVertex.getNeighborIterator();

            while (neighbors.hasNext()){
                VertexInterface<T> nextNeighbor = neighbors.next();

                if (!nextNeighbor.isVisited()){
                    nextNeighbor.visit();
                    vertexQueue.enqueue(nextNeighbor);
                }
            }
        }
        return traversalOrder;
    }

    @Override
    public QueueInterface<T> getDepthFirstTraversal(T origin) {
        // TODO Task 2: Implement iterative depth-first traversal using
        // StackInterface and LinkedStack. Recursion does not meet the requirement.
        // Preserve neighbor insertion order as defined in PROJECT.md.
        resetVertices();
        VertexInterface<T> originVertex = requireOrigin(origin);

        QueueInterface<T> traversalOrder = new LinkedQueue<>();
        StackInterface<VertexInterface<T>> vertexStack = new LinkedStack<>();

        originVertex.visit();
        traversalOrder.enqueue(originVertex.getLabel());
        vertexStack.push(originVertex);

        while(!vertexStack.isEmpty()){
            VertexInterface<T> topVertex = vertexStack.peek();
            VertexInterface<T> nextNeighbor = topVertex.getUnvisitedNeighbor();
            if (nextNeighbor != null){
                nextNeighbor.visit();
                traversalOrder.enqueue(nextNeighbor.getLabel());
                vertexStack.push(nextNeighbor);
            }
            else{
                vertexStack.pop();
            }
        }
        return traversalOrder;
    }


    @Override
    public GraphInterface<T> getBreadthFirstTree(T origin) {
        // TODO Task 3: Return a NEW graph containing the BFS traversal-tree edges.
        // Do not return or modify this graph.
        resetVertices();
        VertexInterface<T> originVertex = requireOrigin(origin);
        GraphInterface<T> tree = new AdjacencyListDirectedGraph<>();
        QueueInterface<VertexInterface<T>> vertexQueue = new LinkedQueue<>();

        tree.addVertex(originVertex.getLabel());
        originVertex.visit();
        vertexQueue.enqueue(originVertex);

        while(!vertexQueue.isEmpty()){
            VertexInterface<T> frontVertex = vertexQueue.dequeue();
            Iterator<VertexInterface<T>> neighbors = frontVertex.getNeighborIterator();

            while (neighbors.hasNext()){
                VertexInterface<T> nextNeighbor = neighbors.next();

                if (!nextNeighbor.isVisited()){
                    nextNeighbor.visit();

                    tree.addVertex(nextNeighbor.getLabel());
                    tree.addEdge(frontVertex.getLabel(), nextNeighbor.getLabel());

                    vertexQueue.enqueue(nextNeighbor);
                }
            }
        }
        return tree;
    }
        

    @Override
    public GraphInterface<T> getDepthFirstTree(T origin) {
        // TODO Task 3: Return a NEW graph containing the DFS traversal-tree edges.
        // Do not return or modify this graph.
        resetVertices();
        VertexInterface<T> originVertex = requireOrigin(origin);
        GraphInterface<T> tree = new AdjacencyListDirectedGraph<>();
        StackInterface<VertexInterface<T>> vertexStack = new LinkedStack<>();

        tree.addVertex(originVertex.getLabel());
        originVertex.visit();
        vertexStack.push(originVertex);

        while(!vertexStack.isEmpty()){
            VertexInterface<T> topVertex = vertexStack.peek();
            VertexInterface<T> nextNeighbor = topVertex.getUnvisitedNeighbor();

            if (nextNeighbor != null){
                nextNeighbor.visit();

                tree.addVertex(nextNeighbor.getLabel());
                tree.addEdge(topVertex.getLabel(), nextNeighbor.getLabel());
                vertexStack.push(nextNeighbor);
            }
            else{
                vertexStack.pop();
            }
        }
        return tree;
    }

}
