package models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, Product> cartItems;

    public Cart() {
        cartItems = new HashMap<>();
    }

    // Adding the getter method
    // returns the entire map containing the all products and the respective quantities
    public Map<Integer, Product> getCartItems() {
        return cartItems;
    }


    // Adding the addToCart method

    public void addToCart(Product product) {
        cartItems.put(product, cartItems.getOrDefault(product, 0) + 1);
        product.setQuantity(cartItems.get(product).getQuantity() - 1);
    }

    //removeFromCart method

    public void removeFromCart(Product product) {

        if (cartItems.containsKey(product)) {
            int currentQuantity = cartItems.get(product).getQuantity();
            if (currentQuantity == 1) {
                cartItems.remove(product);
            } else {
                cartItems.put(currentQuantity - 1, product);
            }
            product.setQuantity(product.getQuantity() + 1);
        }
    }
// get the total cost method
    public double getTotalCost() {
        return cartItems.entrySet().stream()
                .mapToDouble(entry ->entry.getKey().getPrice() * entry.getValue()).sum();
    }

    // clearing the cartItems
    public void clearCart() {
        cartItems.clear();

    }
}
