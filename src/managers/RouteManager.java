package managers;

import dsa.Dijkstra;
import dsa.Graph;
import java.util.Scanner;

public class RouteManager {
    private Graph graph = new Graph();
    private Dijkstra dijkstra = new Dijkstra();
    private Scanner sc = new Scanner(System.in);

    public RouteManager() {
        graph.addRoute("Hyderabad", "Vijayawada", 275);
        graph.addRoute("Hyderabad", "Warangal", 150);
        graph.addRoute("Warangal", "Vijayawada", 180);
        graph.addRoute("Vijayawada", "Visakhapatnam", 350);
        graph.addRoute("Warangal", "Visakhapatnam", 420);
        graph.addRoute("Vijayawada", "Guntur", 32);
        graph.addRoute("Visakhapatnam", "Rajahmundry", 190);
        graph.addRoute("Rajahmundry", "Vijayawada", 160);
        graph.addRoute("Hyderabad", "Kurnool", 210);
        graph.addRoute("Kurnool", "Anantapur", 150);
        graph.addRoute("Anantapur", "Bengaluru", 215);
        graph.addRoute("Kurnool", "Bengaluru", 360);
        graph.addRoute("Vijayawada", "Nellore", 280);
        graph.addRoute("Guntur", "Nellore", 250);
        graph.addRoute("Nellore", "Chennai", 175);
        graph.addRoute("Tirupati", "Chennai", 135);
        graph.addRoute("Tirupati", "Bengaluru", 250);
    }

    public void menu() {
        int choice;
        do {
            System.out.println("\n===== Route Management =====");
            System.out.println("1. Display Routes");
            System.out.println("2. Shortest Route");
            System.out.println("3. Connectivity Check (BFS)");
            System.out.println("4. Cycle/Loop Detection (DFS)");
            System.out.println("5. Minimum Spanning Tree (MST)");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    graph.displayRoutes();
                    break;
                case 2:
                    System.out.print("Enter Source : ");
                    String sourceInput = sc.nextLine().trim();
                    String matchedSource = null;
                    for (String loc : graph.getLocations()) {
                        if (loc.equalsIgnoreCase(sourceInput)) {
                            matchedSource = loc;
                            break;
                        }
                    }
                    if (matchedSource == null) {
                        System.out.println("Error: Location '" + sourceInput + "' does not exist in the transport network.");
                    } else {
                        dijkstra.shortestPath(graph, matchedSource);
                    }
                    break;
                case 3:
                    System.out.print("Enter Source Location : ");
                    String startInput = sc.nextLine().trim();
                    String matchedStart = null;
                    for (String loc : graph.getLocations()) {
                        if (loc.equalsIgnoreCase(startInput)) {
                            matchedStart = loc;
                            break;
                        }
                    }
                    if (matchedStart == null) {
                        System.out.println("Error: Location '" + startInput + "' does not exist in the transport network.");
                        break;
                    }
                    System.out.print("Enter Destination Location : ");
                    String endInput = sc.nextLine().trim();
                    String matchedEnd = null;
                    for (String loc : graph.getLocations()) {
                        if (loc.equalsIgnoreCase(endInput)) {
                            matchedEnd = loc;
                            break;
                        }
                    }
                    if (matchedEnd == null) {
                        System.out.println("Error: Location '" + endInput + "' does not exist in the transport network.");
                        break;
                    }
                    boolean connected = graph.checkConnectivity(matchedStart, matchedEnd);
                    if (connected) {
                        System.out.println("Result: " + matchedStart + " and " + matchedEnd + " are connected in the logistics network.");
                    } else {
                        System.out.println("Result: No path exists between " + matchedStart + " and " + matchedEnd + ".");
                    }
                    break;
                case 4:
                    boolean cycle = graph.hasCycle();
                    if (cycle) {
                        System.out.println("Anomaly Detected: The routing network contains cycle(s)/loop(s).");
                    } else {
                        System.out.println("Network clear: The routing network has no loops.");
                    }
                    break;
                case 5:
                    graph.displayMST();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (true);
    }

    public Graph getGraph() {
        return this.graph;
    }
}