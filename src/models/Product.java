package models;

public class Product {
    private int productId;
    private String productName;
    private String category;
    private double price;
    private int quantity;
    private double weight;

    public Product() {
    }

    public Product(int productId, String productName, String category, double price, int quantity, double weight) {
        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.weight = weight;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getWeight() {
        return weight;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void deductStock(int qty) {
        if (qty <= quantity) {
            quantity -= qty;
        } else {
            System.out.println("Insufficient stock.");
        }
    }

    public void displayProduct() {
        System.out.println("\n----- Product Details -----");
        System.out.println("Product ID : " + productId);
        System.out.println("Name       : " + productName);
        System.out.println("Category   : " + category);
        System.out.println("Price      : ₹" + price);
        System.out.println("Quantity   : " + quantity);
        System.out.println("Weight     : " + weight + " kg");
    }

    public void printRow() {
        System.out.printf("| %-10d | %-18s | %-15s | %-10.2f | %-8d | %-10.2f |\n",
                productId,
                productName,
                category,
                price,
                quantity,
                weight);
    }

    @Override
    public String toString() {
        return productId + "," + productName + "," + category + "," +
               price + "," + quantity + "," + weight;
    }
}