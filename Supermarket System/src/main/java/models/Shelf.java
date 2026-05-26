package models;

// Represents a shelf that holds GoodItems in a linked list
public class Shelf {
    private int shelfNumber;
    LinkedList<GoodItem> items;

    // Constructor initializes shelf with a number and an empty item list
    public Shelf(int shelfNumber) {
        this.shelfNumber = shelfNumber;
        this.items = new LinkedList<>();
    }

    // Returns the shelf number
    public int getShelfNumber() {
        return shelfNumber;
    }

    // Updates the shelf number
    public void setShelfNumber(int shelfNumber) {
        this.shelfNumber = shelfNumber;
    }

    // Adds a new GoodItem to the shelf
    public void addGoodItems(GoodItem item) {
        items.add(item);
    }

    // Returns how many items are currently on the shelf
    public int getItemsCount() {
        return items.getSize();
    }

    // Returns the list of all GoodItems on the shelf
    public LinkedList<GoodItem> getGoodItems() {
        return items;
    }


    // Calculates the total value of all GoodItems on the shelf
    public double getTotalValue() {
        double total = 0;
        for (int i = 0; i < items.getSize(); i++) {
            total += items.get(i).getTotalValue();
        }
        return total;
    }

    // Returns a string representation of the shelf for debugging/logging
    @Override
    public String toString() {
        return "Shelf{" +
                "shelfNumber=" + shelfNumber +
                ", items=" + items +
                '}';
    }
}
