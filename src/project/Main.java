package project;

import java.util.Scanner;
import dsa.DatabaseHelper;
import managers.InventoryManager;
import managers.ReportManager;
import managers.RouteManager;
import managers.ShipmentManager;
import managers.VehicleManager;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseHelper.initializeDatabase();
        RouteManager routeManager = new RouteManager();
        ShipmentManager shipmentManager = new ShipmentManager(routeManager);
        InventoryManager inventoryManager = new InventoryManager();
        VehicleManager vehicleManager = new VehicleManager();
        ReportManager reportManager = new ReportManager();
        int choice;
        do {
            System.out.println("\n==========================================");
            System.out.println(" SMARTLOGIX");
            System.out.println(" Logistics & Supply Chain Optimization");
            System.out.println("==========================================");
            System.out.println("1. Shipment Management");
            System.out.println("2. Inventory Management");
            System.out.println("3. Route Management");
            System.out.println("4. Vehicle Scheduling");
            System.out.println("5. Reports & Analytics");
            System.out.println("6. Exit");
            System.out.print("\nEnter your choice : ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    shipmentManager.menu();
                    break;
                case 2:
                    inventoryManager.menu();
                    break;
                case 3:
                    routeManager.menu();
                    break;
                case 4:
                    vehicleManager.menu();
                    break;
                case 5:
                    reportManager.menu();
                    break;
                case 6:
                    System.out.println("\nThank you for using SmartLogix!");
                    break;
                default:
                    System.out.println("\nInvalid Choice.");
            }
        } while (choice != 6);
        sc.close();
    }
}