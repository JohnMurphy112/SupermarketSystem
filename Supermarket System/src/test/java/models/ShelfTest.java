package models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShelfTest {
    private Shelf shelf;

    @BeforeEach
    void setUp() {
        // Create a fresh Shelf object with ID 1 before every test run
        shelf = new Shelf(1);
    }

    @Test
    void testAddItem() {
        // Create a GoodItem (Milk) and add it to the shelf
        GoodItem item = new GoodItem("Milk", 1000, 1.49, 10, "Refrigerated", "milk.jpg");
        shelf.addGoodItems(item);
        // Verify the shelf now reports exactly 1 unique item type in its list
        assertEquals(1, shelf.getItemsCount());
    }

    @Test
    void testGetTotalValue() {
        // Create two items with different quantities and prices
        // Item 1: 5 units @ 2.00 = 10.00
        GoodItem item1 = new GoodItem("Item1", 100, 2.00, 5, "Unrefrigerated", "");
        // Item 2: 10 units @ 3.00 = 30.00
        GoodItem item2 = new GoodItem("Item2", 200, 3.00, 10, "Unrefrigerated", "");

        // Add both items to the shelf
        shelf.addGoodItems(item1);
        shelf.addGoodItems(item2);

        // Verify total value is 40.00 (10.00 + 30.00) with a small delta for float comparison
        assertEquals(40.00, shelf.getTotalValue(), 0.01);
    }



}