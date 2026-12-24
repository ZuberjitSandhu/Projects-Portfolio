package edu.cpp.cs2400.project3.graph;

/**
 * Basic operations for a directed, unweighted graph.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 *
 * @param <T> vertex-label type
 */
public interface BasicGraphInterface<T> {
    /** Adds a vertex whose non-null label is not already present. */
    boolean addVertex(T vertexLabel);

    /** Adds a directed edge from {@code begin} to {@code end}. */
    boolean addEdge(T begin, T end);

    /** Returns whether the directed edge {@code begin -> end} exists. */
    boolean hasEdge(T begin, T end);

    /** Returns whether the graph has no vertices. */
    boolean isEmpty();

    /** Returns the number of vertices. */
    int getNumberOfVertices();

    /** Returns the number of directed edges. */
    int getNumberOfEdges();

    /** Removes all vertices and edges. */
    void clear();
}
