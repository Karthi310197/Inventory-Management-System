
package Ui;

import models.Cart;
import models.Inventory;
import models.Product;

import javax.swing.*;
import java.awt.*;

//Initialize Components in Constructor

public class PointOfSale extends JFrame {

    private final Inventory inventory;
    private final Cart cart;
    private final JFrame previousScreen;

    private JList<Product> inventoryList;

    public PointOfSale(Inventory inventory, Cart cart, JFrame previousScreen) {
        this.inventory = inventory;
        this.cart = cart;
        this.previousScreen = previousScreen;

        // Set up windows for POS

        setTitle("Point of Sale");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);


        // Inventory Panel
        JPanel inventoryPanel = new JPanel(new BorderLayout());
        JLabel inventoryLabel = new JLabel("Inventory:");
        inventoryList = new JList<>(new DefaultListModel<>());
        JScrollPane inventoryScrollPane = new JScrollPane(inventoryList);
        JButton addToCartButton = new JButton("Add to Cart");

        inventoryPanel.add(inventoryLabel, BorderLayout.NORTH);
        inventoryPanel.add(inventoryScrollPane, BorderLayout.CENTER);
        inventoryPanel.add(addToCartButton, BorderLayout.SOUTH);

    }
}