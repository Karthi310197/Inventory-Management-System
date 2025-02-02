package Ui;

import models.Inventory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class InventoryManager extends JFrame {

    private final JFrame previousScreen;
    private  Inventory inventory;
    private JTable inventoryTable;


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

}

    private void loadInventoryData(DefaultTableModel tableModel) {
    }

    public void setVisible(boolean b) {
    }
}
