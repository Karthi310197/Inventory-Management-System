package Ui;

import models.Inventory;
import models.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class InventoryManager extends JFrame {

    private final JFrame previousScreen;
    private Inventory inventory;
    private JTable inventoryTable;
    private JTextField searchField;
    private JTextField filterValueField;
    private JComboBox<String> filterDropdown;


    // Setting up the UI
    public InventoryManager(Inventory inventory, JFrame previousScreen) {

        setTitle("Inventory Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        this.inventory = inventory;
        this.previousScreen = previousScreen;


        // Creating the table
        String[] columns = {"ID", "Name", "Description", "Price", "Quantity"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        inventoryTable = new JTable(tableModel);
        loadInventoryData(tableModel);  // fills the table with data from inventory.


        // Adding Table to Scroll Pane
        JScrollPane tableScrollPane = new JScrollPane(inventoryTable);
        add(tableScrollPane, BorderLayout.CENTER);


        // Create buttons
        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Product");
        JButton editButton = new JButton("Edit Product");
        JButton deleteButton = new JButton("Delete Product");
        JButton backButton = new JButton("Back");


        // Adding the buttons
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(backButton);

        // Positions of the buttons
        add(buttonPanel, BorderLayout.SOUTH);


        // Create filter panel
        JPanel filterPanel = new JPanel(new FlowLayout());
        filterDropdown = new JComboBox<>(new String[]{"All", "Quantity >=", "Quantity <="});
        filterValueField = new JTextField(10);
        JButton filterButton = new JButton("Filter");

        // Add components to filter panel
        filterPanel.add(new JLabel("Filter By: "));
        filterPanel.add(filterDropdown);
        filterPanel.add(filterValueField);
        filterPanel.add(filterButton);


        // Create search panel
        JPanel searchPanel = new JPanel(new BorderLayout());
        searchField = new JTextField();
        JButton searchButton = new JButton("Search");
        JButton clearSearchButton = new JButton("Clear Search"); // New button

        // Create a sub-panel for buttons to align them properly
        JPanel searchButtonPanel = new JPanel(new FlowLayout());
        searchButtonPanel.add(searchButton);
        searchButtonPanel.add(clearSearchButton);


        //Position of the buttons
        searchPanel.add(new JLabel("Search: "), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchButtonPanel, BorderLayout.EAST);

        // Create a container panel to hold both filter and search panels
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1)); // Two rows, one for search and one for filter

        // Add filter and search panels to the topPanel
        topPanel.add(filterPanel);
        topPanel.add(searchPanel);

        // Add the topPanel to the NORTH region
        add(topPanel, BorderLayout.NORTH);

        // Attach action listener to filter button
        filterButton.addActionListener(e -> filterProducts((DefaultTableModel) inventoryTable.getModel()));

        // Attach action listener to search button
        searchButton.addActionListener(e -> searchProduct());
        searchField.addActionListener(e -> searchProduct()); // Enable pressing Enter to search

        // Attach action listener to clear search button
        clearSearchButton.addActionListener(e -> {
            searchField.setText(""); // Clear search field
            loadInventoryData((DefaultTableModel) inventoryTable.getModel()); // Reload full inventory
        });


        // Setting up the Button actions

        addButton.addActionListener(e -> handleAddProduct(tableModel));
        editButton.addActionListener(e -> handleEditProduct(tableModel));
        deleteButton.addActionListener(e -> handleDeleteProduct(tableModel));

        // setting the action for Backbutton it will take to previous screen
        backButton.addActionListener(e -> {
            setVisible(false);
            if (previousScreen != null) {
                previousScreen.setVisible(true); // Return to the previous screen
            }
        });

    }


    private void handleAddProduct(DefaultTableModel tableModel) {

        //Create Input Fields for Product Details

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField quantityField = new JTextField();

        Object[] message = {
                "ID:", idField,
                "Name:", nameField,
                "Description:", descriptionField,
                "Price:", priceField,
                "Quantity:", quantityField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Product", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String id = idField.getText();                                                           // checking the ID validating the Id exists in textfield
                if (inventory.getProducts().stream().anyMatch(p -> p.getId().equals(id))) {
                    JOptionPane.showMessageDialog(this, "Product ID already exists.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;


                }
                String name = nameField.getText();                // retrives the information from textfields
                String description = descriptionField.getText();
                double price = Double.parseDouble(priceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                if (price < 0 || quantity < 0) {                   // ensures the price and quantity
                    JOptionPane.showMessageDialog(this, "Price and quantity must be non-negative.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Product product = new Product(id, name, description, price, quantity);   //validation of products
                inventory.addProduct(product);
                tableModel.addRow(new Object[]{id, name, description, price, quantity});

            } catch (NumberFormatException ex) {                      // Catching the exception error
                JOptionPane.showMessageDialog(this, "Invalid input for price or quantity.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        }
    }

    private void handleEditProduct(DefaultTableModel tableModel) {

        int selectedRow = inventoryTable.getSelectedRow();  //Check if a Product is Selected
        if (selectedRow >= 0) {
            Product product = inventory.getProducts().get(selectedRow);

            JTextField nameField = new JTextField(product.getName());   //checking the input fields
            JTextField descriptionField = new JTextField(product.getDescription());
            JTextField priceField = new JTextField(String.valueOf(product.getPrice()));
            JTextField quantityField = new JTextField(String.valueOf(product.getQuantity()));

            Object[] message = {                         //messages shown in the dialog box
                    "Name:", nameField,
                    "Description:", descriptionField,
                    "Price:", priceField,
                    "Quantity:", quantityField
            };

            int option = JOptionPane.showConfirmDialog(this, message, "Edit Product", JOptionPane.OK_CANCEL_OPTION); // ok option is there for editing the details
            if (option == JOptionPane.OK_OPTION) {      // if Ok option is clicked it will proceed further
                try {
                    String name = nameField.getText();                //ensure that price and quantity are numbers
                    String description = descriptionField.getText();
                    double price = Double.parseDouble(priceField.getText());
                    int quantity = Integer.parseInt(quantityField.getText());

                    if (price < 0 || quantity < 0) {          // checking the products quantities
                        JOptionPane.showMessageDialog(this, "Price and quantity must be non-negative.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    product.setName(name);                   // setting up details which are newly added
                    product.setDescription(description);
                    product.setPrice(price);
                    product.setQuantity(quantity);

                    tableModel.setValueAt(product.getName(), selectedRow, 1);     // update the table and inventory with new details.
                    tableModel.setValueAt(product.getDescription(), selectedRow, 2);
                    tableModel.setValueAt(product.getPrice(), selectedRow, 3);
                    tableModel.setValueAt(product.getQuantity(), selectedRow, 4);

                    inventory.updateProduct(product);

                } catch (NumberFormatException ex) {    // incase of any error the warning message will shows up
                    JOptionPane.showMessageDialog(this, "Invalid input for price or quantity.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a product to edit.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleDeleteProduct(DefaultTableModel tableModel) {
        int selectedRow = inventoryTable.getSelectedRow();   //  select the row from IM
        if (selectedRow >= 0) {                              // If a row should be greater than zero
            Product product = inventory.getProducts().get(selectedRow);
            inventory.removeProduct(product);
            tableModel.removeRow(selectedRow);
        } else {                                                // shows warning message.
            JOptionPane.showMessageDialog(this, "Select a product to delete.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void loadInventoryData(DefaultTableModel tableModel) {

        List<Product> products = inventory.getProducts();//  populates the table with updated inventory data.
        tableModel.setRowCount(0); // Clear the table
        for (Product product : products) {
            tableModel.addRow(new Object[]{
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getPrice(),
                    product.getQuantity()
            });
        }

        if (tableModel.getRowCount() > 0) {
            inventoryTable.setRowSelectionInterval(0, 0); // Auto-select the first row
        }
    }


    private void searchProduct() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        DefaultTableModel tableModel = (DefaultTableModel) inventoryTable.getModel();
        tableModel.setRowCount(0); // Clear table

        List<Product> products = inventory.getProducts();
        for (Product product : products) {
            if (product.getId().toLowerCase().contains(searchTerm) ||
                    product.getName().toLowerCase().contains(searchTerm) ||
                    product.getDescription().toLowerCase().contains(searchTerm)) {

                tableModel.addRow(new Object[]{
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getQuantity()
                });
            }
        }


    }

    private void filterProducts(DefaultTableModel tableModel) {

        String selectedFilter = (String) filterDropdown.getSelectedItem();
        String filterValue = filterValueField.getText().trim();
        tableModel.setRowCount(0); // Clear the table
        try {
            for (Product product : inventory.getProducts()) {
                boolean matches = switch (selectedFilter) {
                    case "All" -> true;
                    case "Quantity >=" -> Integer.parseInt(filterValue) <= product.getQuantity();
                    case "Quantity <=" -> Integer.parseInt(filterValue) >= product.getQuantity();
                    default -> false;
                };

                if (matches) {
                    tableModel.addRow(new Object[]{
                            product.getId(),
                            product.getName(),
                            product.getDescription(),
                            product.getPrice(),
                            product.getQuantity()
                    });
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number format!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}


