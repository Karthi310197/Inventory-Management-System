package models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Product, Integer> cartItems;

    public Cart() {
        cartItems = new HashMap<>();
    }

    // Adding the getter method
    // returns the entire map containing the all products and the respective quantities
    public Map<Product, Integer> getCartItems() {
        return cartItems;
    }


    // Adding the addToCart method

    public void addToCart(Product product) {
        // cartItems.put(product, cartItems.getOrDefault(product, 0) + 1);
        if (product.getQuantity() > 0) { // Ensure stock is available
            cartItems.put(product, cartItems.getOrDefault(product, 0) + 1);
            product.setQuantity(product.getQuantity() - 1); // Decrease inventory quantity
        } else {
            throw new IllegalArgumentException("Product is out of stock.");
        }
    }


    //removeFromCart method

    public void removeFromCart(Product product) {
        if (cartItems.containsKey(product)) {
            int count = cartItems.get(product);
            if (count > 1) {
                cartItems.put(product, count - 1); // Decrease quantity
            } else {
                cartItems.remove(product); // Remove product if quantity is 1
            }
            product.setQuantity(product.getQuantity() + 1); // Restore inventory quantity
        } else {
            throw new IllegalArgumentException("Product is not in the cart.");
        }
    }

    // Get the total cost of all items in the cart
    public double getTotalCost() {
        return cartItems.entrySet().stream()
                .mapToDouble(entry -> entry.getKey().getPrice() * entry.getValue())
                .sum();
    }

    // Clear all items from the cart
    public void clearCart() {
        cartItems.clear();
    }
}