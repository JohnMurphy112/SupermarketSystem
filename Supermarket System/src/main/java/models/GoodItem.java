package models;

// Represents an individual item/good in a warehouse or inventory system.
public class GoodItem {
    private String description;      // A brief description of the item
    private double weight;           // Weight of a single unit (e.g., in kg)
    private double price;            // Price of a single unit
    private int quantity;            // Number of units in stock
    private String temperature;      // Recommended storage temperature (e.g., "Cold", "Room Temp")
    private String photoUrl;         // URL or path to an image of the item

    // Constructor to initialize all fields of the item
    public GoodItem(String description, double weight, double price, int quantity, String temperature, String photoUrl) {
        this.description = description;
        this.weight = weight;
        this.price = price;
        this.quantity = quantity;
        this.temperature = temperature;
        this.photoUrl = photoUrl;
    }

    // Getter and setter for description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Getter and setter for weight
    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Getter and setter for price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Getter and setter for quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter and setter for temperature
    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    // Getter and setter for photo URL
    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    // Calculates total value of this item in stock (unit price × quantity)
    public double getTotalValue() {
        return price * quantity;
    }

    // String representation for debugging or logging
    @Override
    public String toString() {
        return "GoodItem{" +
                "description='" + description + '\'' +
                ", weight=" + weight +
                ", price=" + price +
                ", quantity=" + quantity +
                ", temperature='" + temperature + '\'' +
                ", photoUrl='" + photoUrl + '\'' +
                '}';
    }
}
