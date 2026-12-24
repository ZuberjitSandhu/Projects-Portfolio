package edu.cpp.cs2400.project3.adt;

import java.util.EmptyStackException;

/**
 * A linked implementation of the stack ADT.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 *
 * @param <T> entry type
 */
public final class LinkedStack<T> implements StackInterface<T> {
    private Node topNode;

    /** Creates an empty stack. */
    public LinkedStack() {
        topNode = null;
    }

    @Override
    public void push(T newEntry) {
        topNode = new Node(newEntry, topNode);
    }

    @Override
    public T pop() {
        T top = peek();
        topNode = topNode.next;
        return top;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return topNode.data;
    }

    @Override
    public boolean isEmpty() {
        return topNode == null;
    }

    @Override
    public void clear() {
        topNode = null;
    }

    private final class Node {
        private final T data;
        private final Node next;

        private Node(T dataPortion, Node linkPortion) {
            data = dataPortion;
            next = linkPortion;
        }
    }
}
