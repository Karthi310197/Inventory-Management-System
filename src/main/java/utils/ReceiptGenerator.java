package utils;

import models.Product;

import java.util.Map;

public class ReceiptGenerator {
    public static String generateReceiptText(Map<Product, Integer> cartItems, double totalCost) {
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            double pricePerUnit = product.getPrice();
            double total = pricePerUnit * quantity;
        }
    }

    public static void saveReceiptToFile(String receiptContent, String absolutePath) {
    }
}
