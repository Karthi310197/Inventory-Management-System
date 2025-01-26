package utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import models.Product;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final Gson gson = new Gson();

    public static List<Product> loadInventory(String filepath) {
        try (FileReader reader = new FileReader(filepath)) {
            Type listType = new TypeToken<List<Product>>() {
            }.getType();
            List<Product> products = gson.fromJson(reader, listType);
            if (products == null) {
                System.out.println("File is empty or contains invalid JSON. Initializing empty list");
                return new ArrayList<>();
            }


        }
    }