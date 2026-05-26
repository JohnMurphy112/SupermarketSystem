package models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GoodItemTest {

    private GoodItem item;

    @BeforeEach
    void setUp() {
        // Create a fresh GoodItem object (Cornflakes) before each test
        // Parameters: Name, Weight, Price, Quantity, Temperature, Image Path
        item = new GoodItem("Cornflakes", 720, 3.99, 10, "Unrefrigerated", "photo.jpg");
    }

    @Test
    void testGetters() {
        // Verify that all getter methods return the correct initialized values
        assertEquals("Cornflakes", item.getDescription());
        assertEquals(720, item.getWeight());
        assertEquals(3.99, item.getPrice());
        assertEquals(10, item.getQuantity());
    }

    @Test
    void testTotalValue() {
        // Calculate total value: Price (3.99) * Quantity (10) = 39.90
        assertEquals(39.90, item.getTotalValue(), 0.01);
    }

    @Test
    void testSetQuantity() {
        // Update the quantity to 20
        item.setQuantity(20);

        // Verify the quantity was successfully updated
        assertEquals(20, item.getQuantity());
    }

}
