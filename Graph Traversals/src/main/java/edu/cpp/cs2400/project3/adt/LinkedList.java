package edu.cpp.cs2400.project3.adt;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/** A singly linked implementation of the insertion-ordered list ADT. */
public final class LinkedList<T> implements ListInterface<T> {
    private Node<T> firstNode;
    private Node<T> lastNode;
    private int numberOfEntries;

    @Override
    public boolean add(T newEntry) {
        Node<T> newNode = new Node<>(newEntry);
        if (isEmpty()) {
            firstNode = newNode;
        } else {
            lastNode.next = newNode;
        }
        lastNode = newNode;
        numberOfEntries++;
        return true;
    }

    @Override
    public boolean contains(T anEntry) {
        Iterator<T> entries = getIterator();
        while (entries.hasNext()) {
            if (Objects.equals(anEntry, entries.next())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getLength() {
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public void clear() {
        firstNode = null;
        lastNode = null;
        numberOfEntries = 0;
    }

    @Override
    public Iterator<T> getIterator() {
        return new LinkedIterator<>(firstNode);
    }

    private static final class Node<E> {
        private final E data;
        private Node<E> next;

        private Node(E data) {
            this.data = data;
        }
    }

    private static final class LinkedIterator<E> implements Iterator<E> {
        private Node<E> currentNode;

        private LinkedIterator(Node<E> firstNode) {
            currentNode = firstNode;
        }

        @Override
        public boolean hasNext() {
            return currentNode != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            E nextEntry = currentNode.data;
            currentNode = currentNode.next;
            return nextEntry;
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("List iterators do not remove entries");
        }
    }
}
