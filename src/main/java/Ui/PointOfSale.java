
package Ui;

import models.Cart;
import models.Inventory;
import models.Product;
import utils.ReceiptGenerator;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Map;

//Initialize Components in Constructor

public class PointOfSale extends JFrame {

    private final Inventory inventory;
    private final Cart cart;
    private final JFrame previousScreen;

    private JList<Product> inventoryList;
    private JList<String> cartList;
    private JLabel totalLabel;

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

        // Cart Panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        JLabel cartLabel = new JLabel("Cart:");
        cartList = new JList<>(new DefaultListModel<>());
        JScrollPane cartScrollPane = new JScrollPane(cartList);
        JButton removeFromCartButton = new JButton("Remove from Cart");
        JButton checkoutButton = new JButton("Checkout");
        JButton backButton = new JButton("Back");

        JPanel cartButtonsPanel = new JPanel();
        cartButtonsPanel.add(removeFromCartButton);
        cartButtonsPanel.add(checkoutButton);
        cartButtonsPanel.add(backButton);

        cartPanel.add(cartLabel, BorderLayout.NORTH);
        cartPanel.add(cartScrollPane, BorderLayout.CENTER);
        cartPanel.add(cartButtonsPanel, BorderLayout.SOUTH);


        // Total Label
        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalLabel = new JLabel("Total: $0.00");
        totalPanel.add(totalLabel);

        // Layout Setup
        setLayout(new BorderLayout());
        add(inventoryPanel, BorderLayout.WEST);
        add(cartPanel, BorderLayout.EAST);
        add(totalPanel, BorderLayout.SOUTH);

        // Button actions
        addToCartButton.addActionListener(e -> handleAddToCart());
        removeFromCartButton.addActionListener(e -> handleRemoveFromCart());
        checkoutButton.addActionListener(e -> {
            try {
                handleCheckout();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });


        // Load initial data
        updateInventoryList();
        updateCartList();


        //Back Button Action - Return to Previous Screen**
        backButton.addActionListener(e -> {
            setVisible(false);  // Hide this screen
            previousScreen.setVisible(true);  // Show the previous screen
        });
    }

    private void updateInventoryList() {
        DefaultListModel<Product> model = new DefaultListModel<>();
        for (Product product : inventory.getProducts()) {
            if (product.getQuantity() > 0) {
                model.addElement(product);
            }
        }
        inventoryList.setModel(model);
    }

    private void updateCartList() {
        DefaultListModel<String> model = new DefaultListModel<>();
        for (Map.Entry<Product, Integer> entry : cart.getCartItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            model.addElement(product.getName() + " (x" + quantity + ") - $" + (quantity * product.getPrice()));
        }
        cartList.setModel(model);

        // Update total cost
        totalLabel.setText("Total: $" + String.format("%.2f", cart.getTotalCost()));
    }

    private void handleAddToCart() {
        Product selectedProduct = inventoryList.getSelectedValue();
        if (selectedProduct != null) {
            try {
                cart.addToCart(selectedProduct); // Add product to the cart
                updateInventoryList(); // Update inventory UI
                updateCartList(); // Update cart UI
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select a product to add to the cart.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleRemoveFromCart() {
        int selectedIndex = cartList.getSelectedIndex();
        if (selectedIndex >= 0) {
            String selectedItem = cartList.getSelectedValue();
            String productName = selectedItem.split(" \\(x")[0]; // Extract product name

            // Find the product in the cart
            Product productToRemove = null;
            for (Product product : cart.getCartItems().keySet()) {
                if (product.getName().equals(productName)) {
                    productToRemove = product;
                    break;
                }
            }

            if (productToRemove != null) {
                cart.removeFromCart(productToRemove); // Remove product from the cart
                updateInventoryList(); // Update inventory UI
                updateCartList(); // Update cart UI
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select an item to remove from the cart.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }


    private void handleCheckout() throws IOException {
        if (cart.getCartItems().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cart is empty. Add items before checkout.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Generate receipt content
        String receiptContent = ReceiptGenerator.generateReceiptText(cart.getCartItems(), cart.getTotalCost());

        // Display receipt inside a dialog box
        int confirm = JOptionPane.showConfirmDialog(this, receiptContent, "Receipt Preview", JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE);

        if (confirm != JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(this, "Checkout canceled.", "Canceled", JOptionPane.WARNING_MESSAGE);
            return;  // Do not proceed if user cancels
        }
        // Ask user where to save the receipt
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Receipt");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();

            // Ensure file has a .txt extension
            if (!file.getName().endsWith(".txt")) {
                file = new File(file.getAbsolutePath() + ".txt");
            }

            // Save receipt to file
            ReceiptGenerator.saveReceiptToFile(receiptContent, file.getAbsolutePath());

            JOptionPane.showMessageDialog(this, "Receipt saved successfully at: " + file.getAbsolutePath(), "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Checkout canceled.", "Canceled", JOptionPane.WARNING_MESSAGE);
            return;  // Do not clear cart if user cancels
        }

        cart.clearCart();
        updateCartList();
    }


}

