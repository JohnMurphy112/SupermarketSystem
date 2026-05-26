package models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FloorAreaTest {

    private FloorArea floorArea;

    @BeforeEach
    void setUp() {
        // Initialize a fresh FloorArea object before each test
        // Parameters: Name/Type ("Dairy"), Level/Location ("Ground Floor")
        floorArea = new FloorArea("Dairy", "Ground Floor");
    }

    @Test
    void testAddAisle() {
        // Create a new Aisle object (Cheese aisle)
        Aisle aisle = new Aisle("Cheese", 5.0, "Refrigerated");
        // Add the aisle to the floor area
        floorArea.addAisle(aisle);
        // Verify the floor area now contains exactly 1 aisle
        assertEquals(1, floorArea.getAislesCount());
    }



}