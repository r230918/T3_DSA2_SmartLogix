package dsa;

import java.util.*;

public class Graph {

    private Map<String, List<Edge>> adjList;

    public Graph() {
        adjList = new HashMap<>();
    }

    public void addLocation(String location) {
        adjList.putIfAbsent(location, new ArrayList<>());
    }

    public void addRoute(String source, String destination, int distance) {

        addLocation(source);
        addLocation(destination);

        adjList.get(source).add(new Edge(destination, distance));
        adjList.get(destination).add(new Edge(source, distance));
    }

    public List<Edge> getNeighbors(String location) {
        return adjList.get(location);
    }

    public Set<String> getLocations() {
        return adjList.keySet();
    }

    public void displayRoutes() {

        System.out.println("\n========= TRANSPORT NETWORK =========");

        for (String location : adjList.keySet()) {

            System.out.print(location + " -> ");

            for (Edge edge : adjList.get(location)) {

                System.out.print("(" + edge.destination + ", "
                        + edge.distance + " km) ");
            }

            System.out.println();
        }
    }

    public boolean checkConnectivity(String start, String end) {
        if (!adjList.containsKey(start) || !adjList.containsKey(end)) {
            return false;
        }
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();
        queue.add(start);
        visited.add(start);
        boolean found = false;
        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(end)) {
                found = true;
                break;
            }
            for (Edge edge : adjList.get(current)) {
                if (!visited.contains(edge.destination)) {
                    visited.add(edge.destination);
                    parent.put(edge.destination, current);
                    queue.add(edge.destination);
                }
            }
        }
        if (found) {
            List<String> path = new ArrayList<>();
            String curr = end;
            while (curr != null) {
                path.add(0, curr);
                curr = parent.get(curr);
            }
            System.out.print("Path found (BFS): ");
            for (int i = 0; i < path.size(); i++) {
                System.out.print(path.get(i) + (i < path.size() - 1 ? " -> " : ""));
            }
            System.out.println();
            return true;
        }
        return false;
    }

    public boolean hasCycle() {
        Set<String> visited = new HashSet<>();
        for (String location : adjList.keySet()) {
            if (!visited.contains(location)) {
                if (hasCycleDFS(location, null, visited)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean hasCycleDFS(String current, String parent, Set<String> visited) {
        visited.add(current);
        for (Edge edge : adjList.get(current)) {
            if (!visited.contains(edge.destination)) {
                if (hasCycleDFS(edge.destination, current, visited)) {
                    return true;
                }
            } else if (!edge.destination.equals(parent)) {
                return true;
            }
        }
        return false;
    }

    public void displayMST() {
        if (adjList.isEmpty()) {
            System.out.println("Graph is empty.");
            return;
        }
        String start = adjList.keySet().iterator().next();
        Set<String> inMST = new HashSet<>();
        PriorityQueue<MSTEdge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        inMST.add(start);
        for (Edge edge : adjList.get(start)) {
            pq.add(new MSTEdge(start, edge.destination, edge.distance));
        }
        List<MSTEdge> mstEdges = new ArrayList<>();
        int totalDistance = 0;
        while (!pq.isEmpty() && inMST.size() < adjList.size()) {
            MSTEdge edge = pq.poll();
            if (inMST.contains(edge.u) && inMST.contains(edge.v)) {
                continue;
            }
            String nextNode = inMST.contains(edge.u) ? edge.v : edge.u;
            inMST.add(nextNode);
            mstEdges.add(edge);
            totalDistance += edge.weight;
            for (Edge e : adjList.get(nextNode)) {
                if (!inMST.contains(e.destination)) {
                    pq.add(new MSTEdge(nextNode, e.destination, e.distance));
                }
            }
        }
        System.out.println("\n========= MINIMUM SPANNING TREE (MST) =========");
        for (MSTEdge edge : mstEdges) {
            System.out.println(edge.u + " - " + edge.v + " : " + edge.weight + " km");
        }
        System.out.println("Total MST Route Distance: " + totalDistance + " km");
    }

    private static class MSTEdge {
        String u;
        String v;
        int weight;

        public MSTEdge(String u, String v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    public static class Edge {

        String destination;
        int distance;

        public Edge(String destination, int distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }
}