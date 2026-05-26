package models;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

 class SuperMarketSystemTest {
     // The main system object we will be testing
    private SuperMarketSystem system;

    @BeforeEach
    public void setup() {
        system = new SuperMarketSystem();

// 1. Create a sample item: "Milk", 1.0kg, €2.50, 10 units
        GoodItem item = new GoodItem("Milk", 1.0, 2.5, 10, "Cold", "milk.jpg");

// 2. Create a shelf (ID: 1) and add the milk to it
        Shelf shelf = new Shelf(1);
        shelf.addGoodItems(item);
        // 3. Create an aisle ("Dairy") and add the shelf to it
        Aisle aisle = new Aisle("Dairy", 10.0, "Cold");
        aisle.addShelf(shelf);
        // 4. Create a floor ("Ground Floor", Level 0) and add the aisle
        FloorArea floor = new FloorArea("Ground Floor", "0");
        floor.addAisle(aisle);
        // 5. Finally, add the fully populated floor to the main system
        system.addFloorArea(floor);
    }

    @Test
    public void testAddAndGetFloorArea() {
        // Expecting list size of 1 because we added exactly one floor in setup()
        assertEquals(1, system.getFloorArea().getSize());
    }


     @Test
     public void testSearchFloorAreaByTitle() {
         FloorArea fa = system.SearchFloorAreaByTitle("Ground Floor");

         assertNotNull(fa);
         // Verify the level is correct ("0")
         assertEquals("0", fa.getLevel());
     }


     @Test
     public void testIsAisleUnique() {
         // Should return FALSE because "Dairy" already exists (added in setup)
         assertFalse(system.isAisleUnique("Dairy"));

         // Should return TRUE because "Frozen" does not exist yet
         assertTrue(system.isAisleUnique("Frozen"));
     }


     @Test
     public void testGetTotalValue() {
         // The third parameter (0.001) is the delta for floating-point comparisons
         assertEquals(25.0, system.getTotalValue(), 0.001);
     }


     @Test
     public void testRemoveItemPartialQuantity() {
         // Attempt to remove 5 units
         String result = system.removeItems("Ground Floor", "Dairy", 1, "Milk", 5);

         // Verify the success message tells us 5 remain
         assertEquals("Removed 5 units. 5 remaining", result);
     }


     @Test
     public void testRemoveItemAllQuantity() {
         // Attempt to remove all 10 units
         String result = system.removeItems("Ground Floor", "Dairy", 1, "Milk", 10);

         assertEquals("Removed all Milk from shelf", result);
     }


     @Test
     public void testRemoveItemFromInvalidShelf() {
         // Shelf 99 does not exist (we only created Shelf 1)
         String result = system.removeItems("Ground Floor", "Dairy", 99, "Milk", 5);

         assertEquals("Error: Shelf not found", result);
     }


     @Test
     public void testRemoveItemNotFound() {
         // Shelf 1 exists, but "Juice" was never added to it
         String result = system.removeItems("Ground Floor", "Dairy", 1, "Juice", 5);

         assertEquals("Error: Item not found on shelf", result);
     }

}
