package edu.cpp.cs2400.project3.adt;

/**
 * A minimal interface for the stack ADT used by iterative depth-first search.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 *
 * @param <T> entry type
 */
public interface StackInterface<T> {
    /** Adds an entry to the top of this stack. */
    void push(T newEntry);

    /**
     * Removes and returns the top entry.
     *
     * @throws java.util.EmptyStackException if the stack is empty
     */
    T pop();

    /**
     * Returns the top entry without removing it.
     *
     * @throws java.util.EmptyStackException if the stack is empty
     */
    T peek();

    /** Returns whether this stack contains no entries. */
    boolean isEmpty();

    /** Removes all entries. */
    void clear();
}
