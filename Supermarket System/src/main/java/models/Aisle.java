package models;

// A class representing an Aisle that contains shelves and has properties like name, dimensions, and temperature.
public class Aisle {
    private String name;
    private double dimensions;
    private String temperature;
    LinkedList<Shelf> shelf;

    // Constructor to initialize the aisle with given name, dimensions, and temperature
    public Aisle(String name, double dimensions, String temperature) {
        this.name = name;
        this.dimensions = dimensions;
        this.temperature = temperature;
        this.shelf = new LinkedList<>();  // Initialize an empty linked list of shelves
    }


    // Getter and setter for aisle name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and setter for aisle dimensions
    public double getDimensions() {
        return dimensions;
    }

    public void setDimensions(double dimensions) {
        this.dimensions = dimensions;
    }

    // Getter and setter for aisle temperature
    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    // Returns the entire shelf list
    public LinkedList<Shelf> getShelf() {
        return shelf;
    }

    // Returns the number of shelves in the aisle
    public int getShelfCount() {
        return shelf.getSize();
    }


    public void setShelf(LinkedList<Shelf> shelf) {
        this.shelf = shelf;
    }

    // Adds a single shelf to the shelf list
    public void addShelf(Shelf shelves) {
        shelf.add(shelves);
    }

    // Calculates and returns the total value of all items on all shelves in this aisle
    public double getTotalValue() {
        double total = 0;
        for (int i = 0; i < shelf.getSize(); i++) {
            total += shelf.get(i).getTotalValue();  // Sums up value from each shelf
        }
        return total;
    }
    @Override
    public String toString() {
        return "Aisle{" +
                "name='" + name + '\'' +
                ", dimensions=" + dimensions +
                ", temperature='" + temperature + '\'' +
                ", shelf=" + shelf +
                '}';
    }
}
