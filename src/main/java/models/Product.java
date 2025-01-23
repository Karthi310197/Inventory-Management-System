package models;

import java.io.Serializable;

public class Product implements Serializable {
    private String id;                //Adding the fields
    private String name;
    private String description;
    private double price;
    private int quantity;

    public Product(String id, String name, String description, double price, int quantity) {
    }
}