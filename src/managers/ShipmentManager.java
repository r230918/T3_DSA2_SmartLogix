package managers;

import dsa.AVLTree;
import dsa.DatabaseHelper;
import models.Customer;
import models.Product;
import models.Shipment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ShipmentManager {
    private AVLTree shipmentTree = new AVLTree();
    private Scanner sc = new Scanner(System.in);
    private RouteManager routeManager;
    private int nextShipmentId = 1001;

    public ShipmentManager() {
    }

    public ShipmentManager(RouteManager routeManager) {
        this.routeManager = routeManager;
        loadShipmentsFromDatabase();
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n====== Shipment Management ======");
            System.out.println("1. Add Shipment");
            System.out.println("2. Search Shipment");
            System.out.println("3. Display Shipments");
            System.out.println("4. Update Status");
            System.out.println("5. Delete Shipment");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addShipment();
                    break;
                case 2:
                    searchShipment();
                    break;
                case 3:
                    shipmentTree.display();
                    break;
                case 4:
                    updateStatus();
                    break;
                case 5:
                    deleteShipment();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (true);
    }

    private void addShipment() {
        if (routeManager != null && routeManager.getGraph() != null) {
            routeManager.getGraph().displayRoutes();
        }
        int id = nextShipmentId++;
        System.out.println("Generated Shipment ID : " + id);
        System.out.print("Customer Name : ");
        String cname = sc.nextLine();
        System.out.print("Product Name : ");
        String pname = sc.nextLine();
        System.out.print("Quantity : ");
        int qty = sc.nextInt();
        sc.nextLine();
        String source = validateLocation("Source : ");
        String destination = validateLocation("Destination : ");
        Customer customer = new Customer(id, cname, "", "", "");
        Product product = new Product(id, pname, "General", 0, qty, 0);
        Shipment shipment = new Shipment(id, customer, product, qty, source, destination, "Pending");
        shipmentTree.insert(shipment);
        saveShipmentToDatabase(shipment);
        System.out.println("Shipment Added Successfully.");
    }

    private String validateLocation(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                if (routeManager != null && routeManager.getGraph() != null) {
                    String matchedLocation = null;
                    for (String loc : routeManager.getGraph().getLocations()) {
                        if (loc.equalsIgnoreCase(input)) {
                            matchedLocation = loc;
                            break;
                        }
                    }
                    if (matchedLocation == null) {
                        throw new IllegalArgumentException("Location '" + input + "' does not exist in the transport network.");
                    }
                    return matchedLocation;
                }
                return input;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please enter a valid location from the displayed transport network.");
            }
        }
    }

    private void searchShipment() {
        System.out.print("Enter Shipment ID : ");
        int id = sc.nextInt();
        Shipment shipment = shipmentTree.search(id);
        if (shipment == null) {
            System.out.println("Shipment Not Found.");
        } else {
            shipment.displayShipment();
        }
    }

    private void saveShipmentToDatabase(Shipment shipment) {
        String sql = "INSERT INTO shipments (shipment_id, customer_name, product_name, quantity, source_location, destination_location, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, shipment.getShipmentId());
            pstmt.setString(2, shipment.getCustomer() != null ? shipment.getCustomer().getCustomerName() : "N/A");
            pstmt.setString(3, shipment.getProduct() != null ? shipment.getProduct().getProductName() : "N/A");
            pstmt.setInt(4, shipment.getQuantity());
            pstmt.setString(5, shipment.getSource());
            pstmt.setString(6, shipment.getDestination());
            pstmt.setString(7, shipment.getStatus());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database save skipped / failed. (" + e.getMessage() + ")");
        }
    }

    private void loadShipmentsFromDatabase() {
        String sql = "SELECT * FROM shipments";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("shipment_id");
                String cname = rs.getString("customer_name");
                String pname = rs.getString("product_name");
                int qty = rs.getInt("quantity");
                String source = rs.getString("source_location");
                String destination = rs.getString("destination_location");
                String status = rs.getString("status");
                Customer customer = new Customer(id, cname, "", "", "");
                Product product = new Product(id, pname, "General", 0, qty, 0);
                Shipment shipment = new Shipment(id, customer, product, qty, source, destination, status);
                shipmentTree.insert(shipment);
                if (id >= nextShipmentId) {
                    nextShipmentId = id + 1;
                }
            }
        } catch (SQLException e) {
        }
    }

    private void updateStatus() {
        System.out.print("Enter Shipment ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        Shipment shipment = shipmentTree.search(id);
        if (shipment == null) {
            System.out.println("Shipment Not Found.");
            return;
        }
        System.out.println("Current Status : " + shipment.getStatus());
        System.out.print("Enter New Status : ");
        String newStatus = sc.nextLine().trim();
        shipment.setStatus(newStatus);
        updateShipmentStatusInDatabase(id, newStatus);
        System.out.println("Shipment Status Updated Successfully.");
    }

    private void deleteShipment() {
        System.out.print("Enter Shipment ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        Shipment shipment = shipmentTree.search(id);
        if (shipment == null) {
            System.out.println("Shipment Not Found.");
            return;
        }
        shipmentTree.delete(id);
        deleteShipmentFromDatabase(id);
        System.out.println("Shipment Deleted Successfully.");
    }

    private void updateShipmentStatusInDatabase(int id, String status) {
        String sql = "UPDATE shipments SET status = ? WHERE shipment_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database update skipped / failed. (" + e.getMessage() + ")");
        }
    }

    private void deleteShipmentFromDatabase(int id) {
        String sql = "DELETE FROM shipments WHERE shipment_id = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Note: Database delete skipped / failed. (" + e.getMessage() + ")");
        }
    }
}