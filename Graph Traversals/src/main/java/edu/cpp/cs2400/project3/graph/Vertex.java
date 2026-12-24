package edu.cpp.cs2400.project3.graph;

import edu.cpp.cs2400.project3.adt.LinkedList;
import edu.cpp.cs2400.project3.adt.ListInterface;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A vertex with an insertion-ordered adjacency list.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 */
final class Vertex<T> implements VertexInterface<T> {
    private final T label;
    private final ListInterface<Edge<T>> edgeList;
    private boolean visited;

    Vertex(T vertexLabel) {
        label = Objects.requireNonNull(vertexLabel, "vertex label");
        edgeList = new LinkedList<>();
        visited = false;
    }

    @Override
    public T getLabel() {
        return label;
    }

    @Override
    public void visit() {
        visited = true;
    }

    @Override
    public void unvisit() {
        visited = false;
    }

    @Override
    public boolean isVisited() {
        return visited;
    }

    @Override
    public boolean connect(VertexInterface<T> endVertex) {
        Objects.requireNonNull(endVertex, "end vertex");
        if (this.equals(endVertex)) {
            return false;
        }
        Iterator<Edge<T>> edges = edgeList.getIterator();
        while (edges.hasNext()) {
            if (endVertex.equals(edges.next().vertex)) {
                return false;
            }
        }
        return edgeList.add(new Edge<>(endVertex));
    }

    @Override
    public Iterator<VertexInterface<T>> getNeighborIterator() {
        return new NeighborIterator(edgeList.getIterator());
    }

    @Override
    public VertexInterface<T> getUnvisitedNeighbor() {
        Iterator<VertexInterface<T>> neighbors = getNeighborIterator();
        while (neighbors.hasNext()) {
            VertexInterface<T> nextNeighbor = neighbors.next();
            if (!nextNeighbor.isVisited()) {
                return nextNeighbor;
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Vertex<?> otherVertex = (Vertex<?>) other;
        return label.equals(otherVertex.label);
    }

    @Override
    public int hashCode() {
        return label.hashCode();
    }

    private static final class Edge<T> {
        private final VertexInterface<T> vertex;

        private Edge(VertexInterface<T> endVertex) {
            vertex = endVertex;
        }
    }

    private final class NeighborIterator implements Iterator<VertexInterface<T>> {
        private final Iterator<Edge<T>> edges;

        private NeighborIterator(Iterator<Edge<T>> edges) {
            this.edges = edges;
        }

        @Override
        public boolean hasNext() {
            return edges.hasNext();
        }

        @Override
        public VertexInterface<T> next() {
            if (!edges.hasNext()) {
                throw new NoSuchElementException();
            }
            return edges.next().vertex;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Graph neighbors are read-only");
        }
    }
}
