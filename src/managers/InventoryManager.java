package managers;

import dsa.BTree;
import dsa.DatabaseHelper;
import models.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InventoryManager {
    private BTree inventory = new BTree();
    private Scanner sc = new Scanner(System.in);
    private int nextProductId = 101;

    public InventoryManager() {
        loadProductsFromDatabase();
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n====== Inventory Management ======");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Display Inventory");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Product");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    searchProduct();
                    break;
                case 3:
                    inventory.display();
                    break;
                case 4:
                    updateStock();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (true);
    }

    private void addProduct() {
        int id = nextProductId++;
        System.out.println("Generated Product ID : " + id);
        System.out.print("Product Name : ");
        String name = sc.nextLine();
        System.out.print("Category : ");
        String category = sc.nextLine();
        System.out.print("Price : ");
        double price = sc.nextDouble();
        System.out.print("Quantity : ");
        int qty = sc.nextInt();
        System.out.print("Weight : ");
        double weight = sc.nextDouble();
        Product product = new Product(id, name, category, price, qty, weight);
        inventory.insert(product);
        saveProductToDatabase(product);
        System.out.println("Product Added Successfully.");
    }

    private void searchProduct() {
        System.out.print("Enter Product ID : ");
        int id = sc.nextInt();
        Product product = inventory.search(id);
        if (product == null) {
            System.out.println("Product Not Found.");
        } else {
            product.displayProduct();
        }
    }

    private void updateStock() {
        System.out.print("Product ID : ");
        int id = sc.nextInt();
        System.out.print("New Quantity : ");
        int qty = sc.nextInt();
        inventory.updateStock(id, qty);
        updateProductStockInDatabase(id, qty);
    }

    private void saveProductToDatabase(Product product) {
        String sql = "INSERT INTO products (product_id, name, category, price, quantity, weight) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, product.getProductId());
            pstmt.setString(2, product.getProductName());
            pstmt.setString(3, product.getCategory());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setInt(5, product.getQuantity());
            pstmt.setDouble(6, product.getWeight());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database save skipped / failed. (" + e.getMessage() + ")");
        }
    }

    private void updateProductStockInDatabase(int id, int qty) {
        String sql = "UPDATE products SET quantity = ? WHERE product_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, qty);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database update skipped / failed. (" + e.getMessage() + ")");
        }
    }

    private void loadProductsFromDatabase() {
        String sql = "SELECT * FROM products";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("product_id");
                String name = rs.getString("name");
                String category = rs.getString("category");
                double price = rs.getDouble("price");
                int qty = rs.getInt("quantity");
                double weight = rs.getDouble("weight");
                Product product = new Product(id, name, category, price, qty, weight);
                inventory.insert(product);
                if (id >= nextProductId) {
                    nextProductId = id + 1;
                }
            }
        } catch (SQLException e) {
        }
    }

    private void deleteProduct() {
        System.out.print("Enter Product ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        Product product = inventory.search(id);
        if (product == null) {
            System.out.println("Product Not Found.");
            return;
        }
        inventory.delete(id);
        deleteProductFromDatabase(id);
        System.out.println("Product Deleted Successfully.");
    }

    private void deleteProductFromDatabase(int id) {
        String sql = "DELETE FROM products WHERE product_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database delete skipped / failed. (" + e.getMessage() + ")");
        }
    }
}