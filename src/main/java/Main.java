import models.Inventory;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        System.out.println("Loaded Inventory: " + inventory.getProducts());
    }
}


