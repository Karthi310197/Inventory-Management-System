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

}
