package edu.cpp.cs2400.project3.graph;

import edu.cpp.cs2400.project3.adt.QueueInterface;

/**
 * Traversal operations for an existing directed graph.
 *
 * <p>The two order methods preserve neighbor insertion order. Each traversal-tree method
 * returns a new graph containing the origin, all vertices reachable from it,
 * and exactly the discovery edges used by the corresponding traversal.</p>
 *
 * @param <T> vertex-label type
 */
public interface GraphAlgorithmsInterface<T> {
    /**
     * Performs iterative breadth-first traversal from {@code origin}.
     *
     * @return a queue of labels in visit order
     * @throws IllegalArgumentException if {@code origin} is null or absent
     */
    QueueInterface<T> getBreadthFirstTraversal(T origin);

    /**
     * Performs iterative depth-first traversal from {@code origin} using a stack.
     *
     * @return a queue of labels in visit order
     * @throws IllegalArgumentException if {@code origin} is null or absent
     */
    QueueInterface<T> getDepthFirstTraversal(T origin);

    /**
     * Builds the breadth-first traversal tree rooted at {@code origin}.
     *
     * @throws IllegalArgumentException if {@code origin} is null or absent
     */
    GraphInterface<T> getBreadthFirstTree(T origin);

    /**
     * Builds the depth-first traversal tree rooted at {@code origin}.
     *
     * @throws IllegalArgumentException if {@code origin} is null or absent
     */
    GraphInterface<T> getDepthFirstTree(T origin);
}
