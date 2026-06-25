package dsa;

import java.util.TreeMap;
import models.Product;

public class BTree {
    private TreeMap<Integer, Product> inventory;

    public BTree() {
        inventory = new TreeMap<>();
    }

    public void insert(Product product) {
        inventory.put(product.getProductId(), product);
    }

    public Product search(int productId) {
        return inventory.get(productId);
    }

    public void delete(int productId) {
        inventory.remove(productId);
    }

    public void display() {
        if (inventory.isEmpty()) {
            System.out.println("\nNo Products Found in Inventory.");
            return;
        }
        System.out.println("\n=========================================================================================");
        System.out.println("| Product ID | Product Name       | Category        | Price      | Quantity | Weight (kg)|");
        System.out.println("=========================================================================================");
        for (Product p : inventory.values()) {
            p.printRow();
        }
        System.out.println("=========================================================================================");
    }

    public void updateStock(int productId, int quantity) {
        Product p = inventory.get(productId);
        if (p != null) {
            p.setQuantity(quantity);
            System.out.println("Stock Updated Successfully");
        } else {
            System.out.println("Product Not Found");
        }
    }
}