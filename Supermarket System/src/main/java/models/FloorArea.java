package models;

// FloorArea class represents a physical floor area that contains multiple aisles.

public class FloorArea {
    private String title;
    private String level;
    private LinkedList<Aisle> aisles;


    // Constructor to initialize a FloorArea with title and level
    public FloorArea(String title, String level) {
        this.title = title;
        this.level = level;
        this.aisles = new LinkedList<>();
    }

    // Getter and setter for title
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    // Getter and setter for level
    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    // Returns the list of aisles
    public LinkedList<Aisle> getAisles() {
        return aisles;
    }

    // Adds a new aisle to the list
    public void addAisle(Aisle aisle) {
        aisles.add(aisle);
    }

    // Returns the number of aisles in the floor area
    public int getAislesCount() {
        return aisles.getSize();
    }

    // Calculates the total value of all items in all aisles
    public double getTotalValue() {
        double total = 0.0;
        for (int i = 0; i < aisles.getSize(); i++) {
            total += aisles.get(i).getTotalValue();
        }
        return total;
    }

    // String representation of the object for debugging or display
    @Override
    public String toString() {
        return "FloorArea{" +
                "title='" + title + '\'' +
                ", level='" + level + '\'' +
                ", aisles=" + aisles +
                '}';
    }


}
