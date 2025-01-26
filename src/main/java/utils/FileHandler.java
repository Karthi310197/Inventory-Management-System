package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import models.Product;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final Gson gson = new Gson();

    public static List<Product> loadInventory(String filepath) {
        System.out.println("Loading inventory from file: " + filepath);                                  // Debugging  the code
        try (FileReader reader = new FileReader(filepath)) {                                             // try to load the inventory
            Type listType = new TypeToken<List<Product>>() {
            }.getType();
            List<Product> products = gson.fromJson(reader, listType);
            if (products == null) {
                System.out.println("File is empty or contains invalid JSON. Initializing empty list");
                return new ArrayList<>();

            }
            System.out.println("Loaded products: " + products);
            return products;

        } catch (IOException e) {
            System.err.println("Error loading inventory file.");                                 // helps to catch the exceptions while loading
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveInventory(List<Product> products, String filepath) {
        System.out.println("Saving inventory to file: " + filepath);                                  // debugging the code
        try (FileWriter writer = new FileWriter(filepath)) {
            gson.toJson(products, writer);
            System.out.println("Products saved successfully.");                                      // implementing to save the product
        } catch (IOException e) {
            System.err.println("Error saving inventory file.");                                       // helps to catch the exceptions while saving
            e.printStackTrace();
        }
    }
}