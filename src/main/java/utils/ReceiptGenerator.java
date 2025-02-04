package utils;

import models.Product;

import java.util.Map;

public class ReceiptGenerator {
    public static String generateReceiptText(Map<Product, Integer> cartItems, double totalCost) {
        StringBuilder receipt = new StringBuilder();
        receipt.append("-----------------------------------------\n");
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            double pricePerUnit = product.getPrice();
            double total = pricePerUnit * quantity;
            receipt.append(String.format("%-4d %-15s %8s %8s\n",
                    quantity, product.getName(),
                    String.format("($%.2f)", pricePerUnit),
                    String.format("$%.2f", total)));

        }
        receipt.append("=========================================\n");
        receipt.append(String.format("%-31s $%.2f\n", "TOTAL", totalCost));
        receipt.append("-----------------------------------------\n");

        return receipt.toString();

        }


    public static void saveReceiptToFile(String receiptContent, String absolutePath) {
    }
}
