package Ui;


import models.Cart;
import models.Inventory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

// Setting the basic welcome screen.

public class WelcomeScreen extends JFrame {
    private Inventory inventory;
    private Cart cart;
    private String currentFilePath;
    private JPanel initialPanel, filePanel;
    private JButton createFileButton, openFileButton, closeFileButton, inventoryManagerButton, pointOfSaleButton;

    public WelcomeScreen() {
        setTitle("Welcome!");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        StartUI();
        showStartUI();

    }

    // Setting up the J(Button, panel and action listeners for welcome screen)
    private void StartUI() {
        //Buttons
        createFileButton = new JButton("Create New File");
        openFileButton = new JButton("Open File");
        closeFileButton = new JButton("Close Filestore");
        inventoryManagerButton = new JButton("Inventory Manager");
        pointOfSaleButton = new JButton("Point of Sale");

        //Panel
        initialPanel = new JPanel();
        initialPanel.add(createFileButton);
        initialPanel.add(openFileButton);

        filePanel = new JPanel();
        filePanel.add(closeFileButton);
        filePanel.add(inventoryManagerButton);
        filePanel.add(pointOfSaleButton);

        //ActionListeners

        createFileButton.addActionListener(this::handleCreateFile);
        openFileButton.addActionListener(this::handleOpenFile);
        closeFileButton.addActionListener(this::handleCloseFile);
        inventoryManagerButton.addActionListener(e -> openInventoryManager());
        pointOfSaleButton.addActionListener(e -> openPointOfSale());

    }

    // Using this function we can display the create new file and open file
    private void showStartUI() {
        getContentPane().removeAll();
        add(initialPanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // For refreshing the File and every time it will refresh and create new.
    private void showFileUI() {
        getContentPane().removeAll();
        add(filePanel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    // For creating the new file for storing the products
    private void handleCreateFile(ActionEvent actionEvent) {
        JFileChooser fileChooser = new JFileChooser();    // This initializes a file chooser dialog that allows the user to pick a file location.
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {  // Display the dialog box
            currentFilePath = fileChooser.getSelectedFile().getAbsolutePath(); //Get the selected file path
            inventory = new Inventory();  // new inventory
            cart = new Cart();            // new cart
            inventory.saveToFile(currentFilePath); //savetoFile
            JOptionPane.showMessageDialog(this, "File created successfully.");   // Dialog box
            showFileUI(); // calls the showFileUI function
        }
    }


// For opening the Existing file which contains the products

    private void handleOpenFile(ActionEvent actionEvent) {
        JFileChooser fileChooser = new JFileChooser();     //initializes a file chooser dialog
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {  //dialog box
            currentFilePath = fileChooser.getSelectedFile().getAbsolutePath(); //Get the selected file path
            inventory = new Inventory();  // new inventory
            cart = new Cart();            // new cart
            inventory.loadFromFile(currentFilePath); //load the File
            JOptionPane.showMessageDialog(this, "File loaded successfully.");   // Dialog box
            showFileUI(); // calls the showFileUI function
        }
    }

    // For closing the file

    private void handleCloseFile(ActionEvent actionEvent) {
        inventory = null;
        cart = null;
        currentFilePath = null;
        JOptionPane.showMessageDialog(this, "File closed successfully.");
        showStartUI();
    }

    // Opening the InventoryManager
    private void openInventoryManager() {
        if (inventory == null) {
            JOptionPane.showMessageDialog(this, "Please create or open a file first.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        InventoryManager inventoryManager = new InventoryManager(inventory, this);
        inventoryManager.setVisible(true);
        this.setVisible(false); // Hide the Welcome screen

    }
//Opening the POS
        private void openPointOfSale () {
            if (inventory == null || cart == null) {
                JOptionPane.showMessageDialog(this, "Please create or open a file first.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            PointOfSale posScreen = new PointOfSale(inventory, cart, this);
            posScreen.setVisible(true);
            this.setVisible(false); // Hide the screen

        }

    }

