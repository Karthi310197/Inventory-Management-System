
package Ui;

import models.Cart;
import models.Inventory;

import javax.swing.*;

//Initialize Components in Constructor

public class PointOfSale extends JFrame {

    private final Inventory inventory;
    private final Cart cart;
    private final JFrame previousScreen;

    public PointOfSale(Inventory inventory, Cart cart, JFrame previousScreen) {
        this.inventory = inventory;
        this.cart = cart;
        this.previousScreen = previousScreen;

        // Set up windows for POS

        setTitle("Point of Sale");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);


    }
}