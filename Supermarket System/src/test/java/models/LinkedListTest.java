package models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {
    private LinkedList<String> list;

    @BeforeEach
    void setUp() {
        // Initialize a fresh, empty LinkedList before each test
        list = new LinkedList<>();
    }

    @Test
    void testAddAndSize() {
        // Verify list starts empty
        assertEquals(0, list.getSize());
        // Add items and verify size increments correctly
        list.add("Item1");
        assertEquals(1, list.getSize());
        list.add("Item2");
        assertEquals(2, list.getSize());
    }

    @Test
    void testGet() {
        // Populate the list with ordered data
        list.add("First");
        list.add("Second");
        // Verify retrieval by index returns the correct elements
        assertEquals("First", list.get(0));
        assertEquals("Second", list.get(1));
    }

    @Test
    void testRemove() {
        // Setup a list with 3 elements: [A, B, C]
        list.add("A");
        list.add("B");
        list.add("C");
        // Remove the element at index 1 ("B")
        list.delete(1);
        // Verify size drops to 2 and "C" shifts down to index 1
        assertEquals(2, list.getSize());
        assertEquals("C", list.get(1));
    }

    @Test
    void testClear() {
        // Add items to the list
        list.add("Item1");
        list.add("Item2");

        // Clear all contents
        list.clear();

        // Verify the list is effectively empty
        assertEquals(0, list.getSize());
        assertTrue(list.isEmpty());
    }

}
