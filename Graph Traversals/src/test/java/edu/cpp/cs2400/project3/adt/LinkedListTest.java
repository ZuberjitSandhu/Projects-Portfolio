package edu.cpp.cs2400.project3.adt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class LinkedListTest {
    @Test
    void appendsEntriesAndIteratesInInsertionOrder() {
        ListInterface<String> entries = new LinkedList<>();

        assertTrue(entries.add("A"));
        assertTrue(entries.add("B"));
        assertTrue(entries.add("C"));
        assertEquals(3, entries.getLength());
        assertTrue(entries.contains("B"));
        assertFalse(entries.contains("D"));

        Iterator<String> iterator = entries.getIterator();
        assertEquals("A", iterator.next());
        assertEquals("B", iterator.next());
        assertEquals("C", iterator.next());
        assertFalse(iterator.hasNext());
    }

    @Test
    void clearEmptiesListAndAllowsReuse() {
        ListInterface<String> entries = new LinkedList<>();
        entries.add("A");
        entries.clear();

        assertTrue(entries.isEmpty());
        assertEquals(0, entries.getLength());
        assertFalse(entries.getIterator().hasNext());

        entries.add("B");
        assertEquals("B", entries.getIterator().next());
    }

    @Test
    void iteratorRejectsRemovalAndThrowsWhenExhausted() {
        ListInterface<String> entries = new LinkedList<>();
        entries.add("A");
        Iterator<String> iterator = entries.getIterator();

        assertEquals("A", iterator.next());
        assertThrows(UnsupportedOperationException.class, iterator::remove);
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
