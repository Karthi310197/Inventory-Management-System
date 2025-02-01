package Ui;

import models.Inventory;

import javax.swing.*;


public class InventoryManager extends JFrame {

// Setting up the UI
    public InventoryManager(Inventory inventory, JFrame previousScreen) {

        setTitle("Inventory Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
}

    public void setVisible(boolean b) {
    }
}
