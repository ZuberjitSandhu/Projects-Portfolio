package edu.cpp.cs2400.project3.graph;

import java.util.Iterator;

/**
 * Internal vertex operations used by the adjacency-list graph.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 */
interface VertexInterface<T> {
    T getLabel();

    void visit();

    void unvisit();

    boolean isVisited();

    boolean connect(VertexInterface<T> endVertex);

    Iterator<VertexInterface<T>> getNeighborIterator();

    VertexInterface<T> getUnvisitedNeighbor();
}
