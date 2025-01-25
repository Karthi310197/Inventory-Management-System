package models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, Product> cartItems;

    public Cart() {
        cartItems = new HashMap<>();
    }
}
