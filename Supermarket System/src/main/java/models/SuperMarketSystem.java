package models;

public class SuperMarketSystem {
    // List of all floor areas in the supermarket
    LinkedList<FloorArea> area;

    // Constructor initializes an empty list of floor areas
    public SuperMarketSystem() {
        this.area = new LinkedList<>();
    }

    // Returns the full list of floor areas
    public LinkedList<FloorArea> getFloorArea() {
        return area;
    }

    // Adds a floor area to the system
    public void addFloorArea(FloorArea fa) {
        area.add(fa);
    }

    // Clears all floor areas from the system
    public void reset() {
        area.clear();
    }

    // Searches for a GoodItem by partial description match
    public GoodItem getGoodItem(String name) {
        for (int i = 0; i < area.getSize(); i++) {
            FloorArea fa = area.get(i);                         // Iterate over each floor
            LinkedList<Aisle> aisles = fa.getAisles();
            for (int j = 0; j < aisles.getSize(); j++) {        // Iterate over aisles
                Aisle aisle = aisles.get(j);
                LinkedList<Shelf> shelf = aisle.getShelf();
                for (int k = 0; k < shelf.getSize(); k++) {     // Iterate over shelves
                    Shelf shelves = shelf.get(k);
                    LinkedList<GoodItem> item = shelves.getGoodItems();
                    for (int l = 0; l < item.getSize(); l++) {  // Iterate over good items
                        GoodItem items = item.get(l);
                        // Compare descriptions ignoring case
                        if (items.getDescription().toLowerCase().contains(name.toLowerCase())) {
                            return items;  // Return first match found
                        }
                    }
                }
            }
        }
        return null;  // No match found
    }

    // Computes the total value of all items in all floor areas
    public double getTotalValue() {
        double total = 0.0;
        for (int i = 0; i < area.getSize(); i++) {
            total += area.get(i).getTotalValue();  // Sum values floor by floor
        }
        return total;
    }

    // Searches for a floor area by exact title match
    public FloorArea SearchFloorAreaByTitle(String title) {
        for (int i = 0; i < area.getSize(); i++) {
            FloorArea fa = area.get(i);
            if (fa.getTitle().equals(title)) {
                return fa;
            }
        }
        return null;  // No floor with given title found
    }

    // Checks if an aisle name is unique across all floor areas
    public boolean isAisleUnique(String name) {
        for (int i = 0; i < area.getSize(); i++) {
            FloorArea fa = area.get(i);
            LinkedList<Aisle> aisle = fa.getAisles();
            for (int j = 0; j < aisle.getSize(); j++) {
                if (aisle.get(j).getName().equals(name)) {
                    return false;  // Duplicate name found
                }
            }
        }
        return true;  // Name is unique
    }
    public boolean isFloorAreaUnique(String name){
        for (int i = 0; i < area.getSize(); i++){
            if (area.get(i).getTitle().equals(name)){
                return false;
            }
        }
        return true;
    }

    // Constructs a detailed textual summary of the entire supermarket hierarchy including all floor areas,
// their aisles, shelves, good items, and total value at each level.
    public String generateReport() {
        // Initialize the report string with a header
        String str = """
            ====== Supermarket Report =======
            
            """;

        // Loop through each floor area in the supermarket
        for (int i = 0; i < area.getSize(); i++) {
            FloorArea fa = area.get(i);  // Get current floor area
            // print floor summary and total value
            str += i + " Floor Area summary: " + fa + " | Total Value: " + fa.getTotalValue() + '\n';
            LinkedList<Aisle> aisle = fa.getAisles();  // Get aisles from current floor
            for (int j = 0; j < aisle.getSize(); j++) {
                Aisle aisles = aisle.get(j);  // Get current aisle
                // print aisle summary and total value
                str += j + " Aisle summary: " + aisles + " | Total Value: " + aisles.getTotalValue() + '\n';
                LinkedList<Shelf> shelf = aisles.getShelf();  // Get shelves in current aisle
                for (int k = 0; k < shelf.getSize(); k++) {
                    Shelf shelves = shelf.get(k);  // Get current shelf
                    // print shelf summary and total value
                    str += k + " Shelf summary: " + shelves + " | Total Value: " + shelves.getTotalValue() + '\n';
                    LinkedList<GoodItem> item = shelves.getGoodItems();  // Get items on the shelf
                    for (int l = 0; l < item.getSize(); l++) {
                        GoodItem items = item.get(l);  // Get current item

                        // print item summary and total value
                        str += l + " Good Item summary: " + items + " | Total Value: " + items.getTotalValue() + '\n';
                    }
                }
            }
        }

        // print the grand total value for the entire supermarket
        str += "Total Value: " + getTotalValue();
        return str;
    }


    // Removes a specified GoodItem or reduces its quantity based on a description match and location.
// Accepts the floor area title, aisle name, shelf number, item description, and quantity to remove.
// If quantityToRemove is -1 or more than or equal to the item quantity, the item is fully removed.
    public String removeItems(String floorTitle, String aisleName, int shelfNum, String itemDesc, int quantityToRemove) {

        // Step 1: Search for the specified FloorArea by its title
        FloorArea fa = SearchFloorAreaByTitle(floorTitle);
        if (fa == null) {
            // Floor area not found, terminate early
            return "Error: Floor area not found";
        }
        // Step 2: From the found floor, search for the Aisle by name
        LinkedList<Aisle> aisles = fa.getAisles();
        Aisle foundAisle = null;
        for (int i = 0; i < aisles.getSize(); i++) {
            if (aisles.get(i).getName().equals(aisleName)) {
                foundAisle = aisles.get(i);  // Aisle matched
                break;
            }
        }
        if (foundAisle == null) {
            // Aisle with specified name not found
            return "Error: Aisle not found";
        }
        // Step 3: From the found aisle, search for the Shelf by shelf number
        LinkedList<Shelf> shelves = foundAisle.getShelf();
        Shelf foundShelf = null;
        for (int i = 0; i < shelves.getSize(); i++) {
            if (shelves.get(i).getShelfNumber() == shelfNum) {
                foundShelf = shelves.get(i);  // Shelf matched
                break;
            }
        }
        if (foundShelf == null) {
            // Shelf number not found in aisle
            return "Error: Shelf not found";
        }
        // Step 4: From the found shelf, look for the GoodItem by exact description match
        LinkedList<GoodItem> items = foundShelf.getGoodItems();
        for (int i = 0; i < items.getSize(); i++) {
            GoodItem item = items.get(i);

            // Match item by description (case-sensitive exact match)
            if (item.getDescription().equals(itemDesc)) {

                // Case A: Remove all items if quantityToRemove is -1 or more than available
                if (quantityToRemove == -1 || quantityToRemove >= item.getQuantity()) {
                    items.delete(i);
                    return "Removed all " + item.getDescription() + " from shelf";
                } else {
                    // Case B: Partial removal — just reduce the quantity
                    item.setQuantity(item.getQuantity() - quantityToRemove);
                    return "Removed " + quantityToRemove + " units. " +
                            item.getQuantity() + " remaining";
                }
            }
        }
        // Step 5: If item wasn't found on the shelf, return error message
        return "Error: Item not found on shelf";
    }
}
