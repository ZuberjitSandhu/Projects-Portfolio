package edu.cpp.cs2400.project3.adt;

import java.util.NoSuchElementException;

/**
 * A linked implementation of the queue ADT with front and back references.
 *
 * <p>Adapted for CS 2400 from the reader source for Carrano and Henry,
 * <em>Data Structures and Abstractions with Java</em>, 5th edition.</p>
 *
 * @param <T> entry type
 */
public final class LinkedQueue<T> implements QueueInterface<T> {
    private Node firstNode;
    private Node lastNode;

    /** Creates an empty queue. */
    public LinkedQueue() {
        firstNode = null;
        lastNode = null;
    }

    @Override
    public void enqueue(T newEntry) {
        Node newNode = new Node(newEntry, null);
        if (isEmpty()) {
            firstNode = newNode;
        } else {
            lastNode.next = newNode;
        }
        lastNode = newNode;
    }

    @Override
    public T dequeue() {
        T front = getFront();
        firstNode = firstNode.next;
        if (firstNode == null) {
            lastNode = null;
        }
        return front;
    }

    @Override
    public T getFront() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot inspect an empty queue");
        }
        return firstNode.data;
    }

    @Override
    public boolean isEmpty() {
        return firstNode == null;
    }

    @Override
    public void clear() {
        firstNode = null;
        lastNode = null;
    }

    private final class Node {
        private final T data;
        private Node next;

        private Node(T dataPortion, Node nextNode) {
            data = dataPortion;
            next = nextNode;
        }
    }
}
