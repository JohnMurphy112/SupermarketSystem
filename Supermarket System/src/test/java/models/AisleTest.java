package models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AisleTest {

    private Aisle aisle;

    @BeforeEach
    void setUp() {
        // Create a fresh Aisle object before each test
        // Parameters: Name ("Dairy"), Depth/Size (10.0), Temperature ("Refrigerated")
        aisle = new Aisle("Dairy", 10.0, "Refrigerated");
    }

    @Test
    void testAddShelf() {
        // Create two distinct Shelf objects
        Shelf shelf1 = new Shelf(1);
        Shelf shelf2 = new Shelf(2);

        // Add both shelves to the aisle
        aisle.addShelf(shelf1);
        aisle.addShelf(shelf2);
        // Verify the aisle correctly reports containing 2 shelves
        assertEquals(2, aisle.getShelfCount());
    }

    @Test
    void testGetTotalValue() {
        // Create a shelf and add items to it (10 units of Milk @ 1.50 = 15.00)
        Shelf shelf = new Shelf(1);
        GoodItem item = new GoodItem("Milk", 1000, 1.50, 10, "Refrigerated", "");
        shelf.addGoodItems(item);

        // Add the populated shelf to the aisle
        aisle.addShelf(shelf);

        // Verify the aisle's total value aggregates the value of items on its shelves
        assertEquals(15.00, aisle.getTotalValue(), 0.01);
    }

}