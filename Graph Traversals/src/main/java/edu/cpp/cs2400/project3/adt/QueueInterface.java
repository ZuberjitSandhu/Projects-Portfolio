package edu.cpp.cs2400.project3.adt;

/**
 * A minimal interface for the queue ADT used by the graph traversals.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 *
 * @param <T> entry type
 */
public interface QueueInterface<T> {
    /** Adds an entry at the back of this queue. */
    void enqueue(T newEntry);

    /**
     * Removes and returns the front entry.
     *
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    T dequeue();

    /**
     * Returns the front entry without removing it.
     *
     * @throws java.util.NoSuchElementException if the queue is empty
     */
    T getFront();

    /** Returns whether this queue contains no entries. */
    boolean isEmpty();

    /** Removes all entries. */
    void clear();
}
