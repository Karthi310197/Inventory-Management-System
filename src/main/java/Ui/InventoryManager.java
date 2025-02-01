package Ui;

import models.Inventory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class InventoryManager extends JFrame {

    private final JFrame previousScreen;
    private  Inventory inventory;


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


}

    public void setVisible(boolean b) {
    }
}
