package com.example.assignment1_1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import models.*;

/**
 * SuperMarketController
 * This class acts as the main controller for the JavaFX User Interface.
 * It handles all user interactions (button clicks, text input) and communicates
 * with the backend data models (SuperMarketSystem).
 */
public class SuperMarketController {



    //  CREATE/ADD FACILITIES UI COMPONENTS



    // -- Floor Area Controls --
    @FXML private TextField txtFloorTitle;
    @FXML private TextField txtFloorLevel;
    @FXML private Button btnAddFloor;

    // -- Aisle Controls --
    @FXML private ComboBox<String> cmbFloorForAisle;
    @FXML private TextField txtAisleName;
    @FXML private TextField txtAisleDimensions;
    @FXML private TextField txtAisleTemp;
    @FXML private Button btnAddAisle;

    // -- Shelf Controls --
    @FXML private ComboBox<String> cmbFloorForShelf;
    @FXML private ComboBox<String> cmbAisleForShelf;
    @FXML private TextField txtShelfNumber;
    @FXML private Button btnAddShelf;

    // -- Good Item Controls --
    @FXML private ComboBox<String> cmbFloorForItem;
    @FXML private ComboBox<String> cmbAisleForItem;
    @FXML private ComboBox<String> cmbShelfForItem;
    @FXML private TextField txtItemDesc;
    @FXML private TextField txtItemWeight;
    @FXML private TextField txtItemPrice;
    @FXML private TextField txtItemQty;
    @FXML private TextField txtItemTemp;
    @FXML private TextField txtItemPhoto;
    @FXML private Button btnAddItem;
    @FXML private Button btnSmartAddItem;



    // VIEW ALL STOCK UI COMPONENTS


    @FXML private TextArea txtStockReport;
    @FXML private Button btnViewStock;



    //  INTERACTIVE GUI MAP UI COMPONENTS


    @FXML private GridPane mapGrid;
    @FXML private Button btnShowMap;



    //  SEARCH UI COMPONENTS


    @FXML private TextField txtSearch;
    @FXML private TextArea txtSearchResult;
    @FXML private Button btnSearch;



    // REMOVE ITEMS UI COMPONENTS


    @FXML private ComboBox<String> cmbFloorForRemove;
    @FXML private ComboBox<String> cmbAisleForRemove;
    @FXML private ComboBox<String> cmbShelfForRemove;
    @FXML private TextField txtItemDescRemove;
    @FXML private TextField txtRemoveQty;
    @FXML private Button btnRemoveSome;
    @FXML private Button btnRemoveAll;



    //  RESET & SAVE/LOAD UI COMPONENTS


    @FXML private Button btnReset;
    @FXML private Button btnSave;
    @FXML private Button btnLoad;



    // SYSTEM AND DATA MANAGER


    // The main system object that holds all supermarket data (Floors, Aisles, etc.)
    private SuperMarketSystem system = new SuperMarketSystem();
    // Handles XML persistence (Saving/Loading)
    private DataManager dataManager = new DataManager("supermarket.xml");



    /**
     * initialize()
     * This method is automatically called by JavaFX when the view is loaded.
     * It sets up the initial state of the UI, such as populating dropdowns.
     */
    @FXML
    public void initialize() {
        // Populate initial ComboBoxes with any existing data
        refreshAllComboBoxes();

        // Set up cascading ComboBox listeners (Floor -> Aisle -> Shelf)
        setupCascadingComboBoxes();
    }




    // EVENT HANDLERS



    /**
     * Handles adding a new FloorArea to the system.
     * Validates input and checks for duplicate names.
     */
    @FXML
    void handleAddFloorArea(ActionEvent event) {
        String title = txtFloorTitle.getText().trim();
        String level = txtFloorLevel.getText().trim();
        String name = txtFloorTitle.getText().trim(); // Using title as unique name identifier

        // Validation: Check for empty fields
        if (title.isEmpty() || level.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }
        // Validation: Check uniqueness
        if (!system.isFloorAreaUnique(name)){
            showAlert("Error","Floor Area must be unique");
            return;
        }

        // Create and add the floor
        FloorArea fa = new FloorArea(title, level);
        system.addFloorArea(fa);

        showAlert("Success", "Floor Area added: " + title);

        // Cleanup UI
        txtFloorTitle.clear();
        txtFloorLevel.clear();
        refreshAllComboBoxes();
    }

    /**
     * Handles adding a new Aisle to a selected Floor.
     * Requires a Floor to be selected first.
     */
    @FXML
    void handleAddAisle(ActionEvent event) {
        String floorTitle = cmbFloorForAisle.getValue();
        String name = txtAisleName.getText().trim();
        String dimensionsText = txtAisleDimensions.getText().trim();
        String temp = txtAisleTemp.getText().trim();

        // Basic Validation
        if (floorTitle == null || name.isEmpty() || dimensionsText.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }

        // Uniqueness Check
        if (!system.isAisleUnique(name)) {
            showAlert("Error", "Aisle name must be unique!");
            return;
        }

        double dimensions = Double.parseDouble(dimensionsText);
        FloorArea fa = system.SearchFloorAreaByTitle(floorTitle);

        if (fa == null) {
            showAlert("Error", "Floor not found");
            return;
        }

        Aisle aisle = new Aisle(name, dimensions, temp);
        fa.addAisle(aisle);

        showAlert("Success", "Aisle added to " + floorTitle);
        clearAisleFields();
        refreshAllComboBoxes();
    }

    /**
     * Handles adding a Shelf to a selected Aisle.
     */
    @FXML
    void handleAddShelf(ActionEvent event) {
        String floorTitle = cmbFloorForShelf.getValue();
        String aisleName = cmbAisleForShelf.getValue();
        String shelfNumText = txtShelfNumber.getText().trim();

        if (floorTitle == null || aisleName == null || shelfNumText.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }

        int shelfNum = Integer.parseInt(shelfNumText);
        FloorArea fa = system.SearchFloorAreaByTitle(floorTitle);
        Aisle aisle = findAisleByName(fa, aisleName);

        if (aisle == null) {
            showAlert("Error", "Aisle not found");
            return;
        }

        Shelf shelf = new Shelf(shelfNum);
        aisle.addShelf(shelf);

        showAlert("Success", "Shelf " + shelfNum + " added to " + aisleName);
        txtShelfNumber.clear();
        refreshAllComboBoxes();
    }

    /**
     * Standard Add Item: Adds a new GoodItem to a specific Shelf.
     * Does not check for duplicates (allows multiple entries of same item).
     */
    @FXML
    void handleAddGoodItem(ActionEvent event) {
        Shelf shelf = getSelectedShelf();
        if (shelf == null) return;

        String desc = txtItemDesc.getText().trim();
        String weightText = txtItemWeight.getText().trim();
        String priceText = txtItemPrice.getText().trim();
        String qtyText = txtItemQty.getText().trim();
        String temp = txtItemTemp.getText().trim();
        String photo = txtItemPhoto.getText().trim();

        if (desc.isEmpty() || weightText.isEmpty() || priceText.isEmpty() || qtyText.isEmpty()) {
            showAlert("Error", "Please fill all required fields");
            return;
        }

        // Convert string inputs to appropriate numeric types
        double weight = Double.parseDouble(weightText);
        double price = Double.parseDouble(priceText);
        int qty = Integer.parseInt(qtyText);

        GoodItem item = new GoodItem(desc, weight, price, qty, temp, photo);
        shelf.addGoodItems(item);

        showAlert("Success", "Item added: " + desc);
        clearItemFields();
    }

    /**
     * Smart Add: Checks if the item already exists on the shelf.
     * If it exists, updates the quantity. If not, creates a new item.
     */
    @FXML
    void handleSmartAddItem(ActionEvent event) {
        Shelf shelf = getSelectedShelf();
        if (shelf == null) return;

        String desc = txtItemDesc.getText().trim();
        int addQty = Integer.parseInt(txtItemQty.getText().trim());

        // Iterate through existing items on the shelf
        LinkedList<GoodItem> items = shelf.getGoodItems();
        for (int i = 0; i < items.getSize(); i++) {
            GoodItem existing = items.get(i);
            if (existing.getDescription().equalsIgnoreCase(desc)) {
                // Item found! Just update quantity
                existing.setQuantity(existing.getQuantity() + addQty);
                showAlert("Success", "Quantity updated: " + existing.getQuantity());
                clearItemFields();
                return;
            }
        }

        // If loop finishes without finding item, delegate to standard add
        handleAddGoodItem(event);
    }

    /**
     * Generates and displays a hierarchical text report of all stock.
     */
    @FXML
    void handleViewStock(ActionEvent event) {
        String report = system.generateReport();
        txtStockReport.setText(report);
    }

    /**
     * Builds an interactive visual map of the facility.
     * Dynamically adds buttons and labels to the GridPane.
     */
    @FXML
    void handleShowMap(ActionEvent event) {
        mapGrid.getChildren().clear(); // Clear previous map
        int row = 0;

        for (int i = 0; i < system.getFloorArea().getSize(); i++) {
            FloorArea fa = system.getFloorArea().get(i);

            // Add Header for Floor
            addFloorHeader(fa, row++);

            // Add Rows for Aisles
            LinkedList<Aisle> aisles = fa.getAisles();
            for (int j = 0; j < aisles.getSize(); j++) {
                Aisle aisle = aisles.get(j);
                addAisleRow(aisle, row++);
            }
        }
    }

    /**
     * Searches for a GoodItem by description across the entire facility.
     */
    @FXML
    void handleSearch(ActionEvent event) {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            showAlert("Error", "Please enter a search term");
            return;
        }

        GoodItem found = system.getGoodItem(query);

        if (found == null) {
            txtSearchResult.setText("❌ No item found matching: " + query);
        } else {
            txtSearchResult.setText("✅ FOUND:\n\n" + found.toString() +
                    "\n\nTotal Value: €" + found.getTotalValue());
        }
    }

    /**
     * Removes a specific quantity of an item from a shelf.
     */
    @FXML
    void handleRemoveSome(ActionEvent event) {
        String floorTitle = cmbFloorForRemove.getValue();
        String aisleName = cmbAisleForRemove.getValue();
        String shelfNum = cmbShelfForRemove.getValue();
        String itemDesc = txtItemDescRemove.getText().trim();
        String qtyText = txtRemoveQty.getText().trim();

        if (floorTitle == null || aisleName == null || shelfNum == null ||
                itemDesc.isEmpty() || qtyText.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }

        int qtyToRemove = Integer.parseInt(qtyText);
        String result = system.removeItems(floorTitle, aisleName,
                Integer.parseInt(shelfNum), itemDesc, qtyToRemove);
        showAlert("Result", result);
    }

    /**
     * Removes an entire item record (all stock) from a shelf.
     */
    @FXML
    void handleRemoveAll(ActionEvent event) {
        String floorTitle = cmbFloorForRemove.getValue();
        String aisleName = cmbAisleForRemove.getValue();
        String shelfNum = cmbShelfForRemove.getValue();
        String itemDesc = txtItemDescRemove.getText().trim();

        if (floorTitle == null || aisleName == null || shelfNum == null || itemDesc.isEmpty()) {
            showAlert("Error", "Please fill all fields");
            return;
        }

        // Pass -1 to indicate full removal
        String result = system.removeItems(floorTitle, aisleName,
                Integer.parseInt(shelfNum), itemDesc, -1);
        showAlert("Result", result);
    }

    /**
     * Resets the entire system, deleting all data.
     */
    @FXML
    void handleReset(ActionEvent event) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Reset");
        confirm.setHeaderText("Delete ALL data?");
        confirm.setContentText("This action cannot be undone!");

        if (confirm.showAndWait().get() == ButtonType.OK) {
            system.reset();
            showAlert("Success", "All data cleared");
            refreshAllComboBoxes();
            txtStockReport.clear();
            txtSearchResult.clear();
            mapGrid.getChildren().clear();
        }
    }

    /**
     * Persists the current system state to an XML file.
     */
    @FXML
    void handleSave(ActionEvent event) {
        try {
            dataManager.save(system);
            showAlert("Success", "✅ Data saved to supermarket.xml");
        } catch (Exception e) {
            showAlert("Error", "❌ Save failed: " + e.getMessage());
        }
    }

    /**
     * Loads the system state from an XML file.
     */
    @FXML
    void handleLoad(ActionEvent event) {
        try {
            system = dataManager.load();
            showAlert("Success", "✅ Data loaded successfully");
            refreshAllComboBoxes();
        } catch (Exception e) {
            showAlert("Error", "❌ Load failed: " + e.getMessage());
        }
    }




    // HELPER METHODS



    /**
     * Displays a simple information alert dialog to the user.
     */
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Shows detailed information about an aisle in a popup.
     */
    private void showAisleDetails(Aisle aisle) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Aisle Details");
        alert.setHeaderText(aisle.getName());
        alert.setContentText(
                "Temperature: " + aisle.getTemperature() + "\n" +
                        "Dimensions: " + aisle.getDimensions() + "\n" +
                        "Shelves: " + aisle.getShelfCount() + "\n" +
                        "Total Value: €" + String.format("%.2f", aisle.getTotalValue())
        );
        alert.showAndWait();
    }

    // Helper to find an aisle object by name within a floor
    private Aisle findAisleByName(FloorArea fa, String name) {
        if (fa == null) return null;
        for (int i = 0; i < fa.getAisles().getSize(); i++) {
            if (fa.getAisles().get(i).getName().equals(name)) {
                return fa.getAisles().get(i);
            }
        }
        return null;
    }

    /**
     * Logic to retrieve the specific Shelf object based on the 3 dropdowns
     * (Floor -> Aisle -> Shelf).
     */
    private Shelf getSelectedShelf() {
        //  Get user selections from the dropdowns
        String floorTitle = cmbFloorForItem.getValue();
        String aisleName = cmbAisleForItem.getValue();
        String shelfNumStr = cmbShelfForItem.getValue();

        //  Validate selections exist
        if (floorTitle == null || aisleName == null || shelfNumStr == null) {
            showAlert("Error", "Please select Floor, Aisle, and Shelf");
            return null;
        }

        //  Find the Floor
        FloorArea floor = system.SearchFloorAreaByTitle(floorTitle);
        if (floor == null) return null;

        //  Find the Aisle
        Aisle aisle = findAisleByName(floor, aisleName);
        if (aisle == null) return null;

        //  Find the Shelf
        int targetNum = Integer.parseInt(shelfNumStr);
        LinkedList<Shelf> shelves = aisle.getShelf();

        // loop to find matching shelf number
        for (int i = 0; i < shelves.getSize(); i++) {
            Shelf s = shelves.get(i);
            if (s.getShelfNumber() == targetNum) {
                return s; // Found it!
            }
        }

        return null; // Shelf not found
    }


    // Refreshes all root-level ComboBoxes (Floors)
    private void refreshAllComboBoxes() {
        refreshFloorComboBoxes();
    }

    private void refreshFloorComboBoxes() {
        cmbFloorForAisle.getItems().clear();
        cmbFloorForShelf.getItems().clear();
        cmbFloorForItem.getItems().clear();
        cmbFloorForRemove.getItems().clear();

        for (int i = 0; i < system.getFloorArea().getSize(); i++) {
            String title = system.getFloorArea().get(i).getTitle();
            cmbFloorForAisle.getItems().add(title);
            cmbFloorForShelf.getItems().add(title);
            cmbFloorForItem.getItems().add(title);
            cmbFloorForRemove.getItems().add(title);
        }
    }

    // Configures logic for when a parent ComboBox changes (cascading updates)
    private void setupCascadingComboBoxes() {
        // When floor is selected for shelf, update aisle combo
        cmbFloorForShelf.setOnAction(e -> {
            String floor = cmbFloorForShelf.getValue();
            updateAisleCombo(floor, cmbAisleForShelf);
        });

        // When floor is selected for item, update aisle combo
        cmbFloorForItem.setOnAction(e -> {
            String floor = cmbFloorForItem.getValue();
            updateAisleCombo(floor, cmbAisleForItem);
        });

        // When aisle is selected for item, update shelf combo
        cmbAisleForItem.setOnAction(e -> {
            String floor = cmbFloorForItem.getValue();
            String aisle = cmbAisleForItem.getValue();
            updateShelfCombo(floor, aisle, cmbShelfForItem);
        });

        // Same for Remove section
        cmbFloorForRemove.setOnAction(e -> {
            String floor = cmbFloorForRemove.getValue();
            updateAisleCombo(floor, cmbAisleForRemove);
        });

        cmbAisleForRemove.setOnAction(e -> {
            String floor = cmbFloorForRemove.getValue();
            String aisle = cmbAisleForRemove.getValue();
            updateShelfCombo(floor, aisle, cmbShelfForRemove);
        });
    }

    private void updateAisleCombo(String floorTitle, ComboBox<String> aisleCombo) {
        aisleCombo.getItems().clear();
        if (floorTitle == null) return;

        FloorArea fa = system.SearchFloorAreaByTitle(floorTitle);
        if (fa != null) {
            for (int i = 0; i < fa.getAisles().getSize(); i++) {
                aisleCombo.getItems().add(fa.getAisles().get(i).getName());
            }
        }
    }

    private void updateShelfCombo(String floorTitle, String aisleName, ComboBox<String> shelfCombo) {
        shelfCombo.getItems().clear();
        if (floorTitle == null || aisleName == null) return;

        FloorArea fa = system.SearchFloorAreaByTitle(floorTitle);
        Aisle aisle = findAisleByName(fa, aisleName);

        if (aisle != null) {
            for (int i = 0; i < aisle.getShelf().getSize(); i++) {
                shelfCombo.getItems().add(String.valueOf(aisle.getShelf().get(i).getShelfNumber()));
            }
        }
    }

    private void clearAisleFields() {
        txtAisleName.clear();
        txtAisleDimensions.clear();
        txtAisleTemp.clear();
    }

    private void clearItemFields() {
        txtItemDesc.clear();
        txtItemWeight.clear();
        txtItemPrice.clear();
        txtItemQty.clear();
        txtItemTemp.clear();
        txtItemPhoto.clear();
    }

    // Helper: Adds the blue floor header to the map grid
    private void addFloorHeader(FloorArea fa, int row) {
        Label label = new Label("🏢 " + fa.getTitle());
        label.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-padding: 5; -fx-font-weight: bold;");
        label.setMaxWidth(Double.MAX_VALUE); // Stretch to fill width
        mapGrid.add(label, 0, row, 2, 1); // Span 2 columns
    }

    // Helper: Adds the button and price for an aisle to the map grid
    private void addAisleRow(Aisle aisle, int row) {
        Button btn = new Button("📦 " + aisle.getName());
        btn.setStyle("-fx-background-color: #ecf0f1;");
        btn.setOnAction(e -> showAisleDetails(aisle)); // Click action

        Label price = new Label(String.format("€%.2f", aisle.getTotalValue()));
        price.setStyle("-fx-text-fill: green;");

        mapGrid.add(btn, 0, row);
        mapGrid.add(price, 1, row);
    }
}
