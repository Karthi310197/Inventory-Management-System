package listeners;

import models.Product;

import java.util.List;

public interface InventoryChangeListener {
    void onInventoryChange(List<Product> products);
}
