package listeners;

import models.Product;

import java.util.List;

public interface CartChangeListener {
    void onCartChange(List<Product> cartItems);
}
