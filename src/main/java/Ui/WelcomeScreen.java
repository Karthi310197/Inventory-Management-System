package Ui;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

// Setting the basic welcome screen.

public class WelcomeScreen extends JFrame {

    private JButton createFileButton, openFileButton, closeFileButton, inventoryManagerButton, pointOfSaleButton;

    public WelcomeScreen() {
        setTitle("Welcome!");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        StartUI();


    }


    // Setting up the J(Button for welcome screen)
    private void StartUI() {

        createFileButton = new JButton("Create New File");
        openFileButton = new JButton("Open File");
        closeFileButton = new JButton("Close Filestore");
        inventoryManagerButton = new JButton("Inventory Manager");
        pointOfSaleButton = new JButton("Point of Sale");
    }

}
