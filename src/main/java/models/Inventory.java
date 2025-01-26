package models;

import utils.FileHandler;
import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Product> products;

    public Inventory() {
        products = new ArrayList<>();
    }

    public List<Product> getProducts() {
        return products;
    }

    public void addProduct(Product product) {
        products.add(product);

    }

    public void removeProduct(Product product) {
        products.remove(product);

    }

    public void updateProduct(Product product) {

    }

    public void loadFromFile(String filepath) {
        products = FileHandler.loadInventory(filepath);
    }

    public void saveToFile(String filepath) {

        FileHandler.saveInventory(products, filepath);
    }

    private void save() {
        FileHandler.saveInventory(products, "inventory.json");
    }

}

