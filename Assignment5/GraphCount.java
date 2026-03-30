package Assignment5;
import java.util.*;
public class GraphCount {
    int V;
    ArrayList<ArrayList<Integer>> adj;

    // Constructor
    GraphCount(int V) {
        this.V = V;
        adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
    }

    // Add edge
    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u); // undirected graph
    }

    // Count vertices and edges
    void countGraph() {
        int edges = 0;

        for (int i = 0; i < V; i++) {
            edges += adj.get(i).size();
        }

        edges = edges / 2; // each edge counted twice

        System.out.println("Number of vertices: " + V);
        System.out.println("Number of edges: " + edges);
    }

    public static void main(String[] args) {
        GraphCount g = new GraphCount(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);

        g.countGraph();
    }
}