import java.util.*;
class Edge {
    String destination;
    double weight;

    Edge(String destination, double distance, double trafficFactor) {
        this.destination = destination;
        this.weight = distance * trafficFactor;
    }
}
class Pair implements Comparable<Pair> {
    String node;
    double distance;

    Pair(String node, double distance) {
        this.node = node;
        this.distance = distance;
    }

    public int compareTo(Pair other) {
        return Double.compare(this.distance, other.distance);
    }
}
class Graph {
    private Map<String, List<Edge>> adj = new HashMap<>();
    void addIntersection(String node) {
        adj.putIfAbsent(node, new ArrayList<>());
    }
    void addRoad(String src, String dest, double distance, double traffic) {
        adj.get(src).add(new Edge(dest, distance, traffic));
        adj.get(dest).add(new Edge(src, distance, traffic)); // undirected
    }
    void printGraph() {
        System.out.println("Graph Representation:");
        for (String node : adj.keySet()) {
            System.out.print(node + " -> ");
            for (Edge e : adj.get(node)) {
                System.out.print(e.destination + "(" + e.weight + ") ");
            }
            System.out.println();
        }
    }
    void shortestPath(String src) {
        Map<String, Double> dist = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(String node : adj.keySet()) {
            dist.put(node, Double.MAX_VALUE);
        }
        dist.put(src, 0.0);
        pq.add(new Pair(src, 0.0));

        while(!pq.isEmpty()) {
            Pair curr = pq.poll();
            // Traverse neighbors
            for(Edge e : adj.get(curr.node)) {
                double newDist = curr.distance + e.weight;
                if(newDist < dist.get(e.destination)) {
                    dist.put(e.destination, newDist);
                    pq.add(new Pair(e.destination, newDist));
                }
            }
        }
        System.out.println("\nShortest distances from source: " + src);
        for (String node : dist.keySet()) {
            System.out.println(src + " -> " + node + " = " + dist.get(node));
        }
    }
}
// Main class
public class Main {
    public static void main(String[] args) {

        Graph g = new Graph();
        // Create intersections
        g.addIntersection("A");
        g.addIntersection("B");
        g.addIntersection("C");
        g.addIntersection("D");
        // Add roads
        g.addRoad("A", "B", 10, 1.5);
        g.addRoad("A", "C", 5, 1.0);
        g.addRoad("B", "D", 7, 1.2);
        g.addRoad("C", "D", 3, 1.8);
        g.printGraph();
        g.shortestPath("A");
    }
}