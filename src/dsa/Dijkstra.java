package dsa;

import java.util.*;

public class Dijkstra {
    public void shortestPath(Graph graph, String source) {
        if (graph == null || source == null || !graph.getLocations().contains(source)) {
            System.out.println("\nError: Invalid source location '" + source + "'. Cannot calculate shortest paths.");
            return;
        }
        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.distance));
        for (String location : graph.getLocations()) {
            distance.put(location, Integer.MAX_VALUE);
        }
        distance.put(source, 0);
        pq.add(new Node(source, 0));
        while (!pq.isEmpty()) {
            Node current = pq.poll();
            for (Graph.Edge edge : graph.getNeighbors(current.location)) {
                int newDistance = distance.get(current.location) + edge.distance;
                if (newDistance < distance.get(edge.destination)) {
                    distance.put(edge.destination, newDistance);
                    parent.put(edge.destination, current.location);
                    pq.add(new Node(edge.destination, newDistance));
                }
            }
        }
        System.out.println("\n====== Shortest Routes & Paths ======");
        for (String location : distance.keySet()) {
            if (distance.get(location) == Integer.MAX_VALUE) {
                System.out.println(source + " -> " + location + " = Unreachable");
                continue;
            }
            List<String> path = new ArrayList<>();
            String curr = location;
            while (curr != null) {
                path.add(0, curr);
                curr = parent.get(curr);
            }
            System.out.println(source + " -> " + location + " = " + distance.get(location) + " km [Path: " + String.join(" -> ", path) + "]");
        }
    }

    static class Node {
        String location;
        int distance;

        public Node(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }
    }
}