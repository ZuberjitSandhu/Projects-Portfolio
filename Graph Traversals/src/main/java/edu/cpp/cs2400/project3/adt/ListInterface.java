package edu.cpp.cs2400.project3.adt;

import java.util.Iterator;

/**
 * An insertion-ordered list ADT used for graph vertices and adjacency lists.
 *
 * @param <T> entry type
 */
public interface ListInterface<T> {
    /** Appends an entry to the end of the list. */
    boolean add(T newEntry);

    /** Returns whether an equal entry is present. */
    boolean contains(T anEntry);

    /** Returns the number of entries. */
    int getLength();

    /** Returns whether the list has no entries. */
    boolean isEmpty();

    /** Removes all entries. */
    void clear();

    /** Returns an iterator over entries in insertion order. */
    Iterator<T> getIterator();
}
