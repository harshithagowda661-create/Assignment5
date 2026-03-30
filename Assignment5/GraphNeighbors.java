package Assignment5;
import java.util.*;
public class GraphNeighbors {
    int V;
    ArrayList<ArrayList<Integer>> adj;

    // Constructor
    GraphNeighbors(int V) {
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

    // Print neighbors of a node
    void printNeighbors(int node) {
        System.out.print("Neighbors of node " + node + ": ");
        for (int neighbor : adj.get(node)) {
            System.out.print(neighbor + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        GraphNeighbors g = new GraphNeighbors(5);

        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(1, 4);

        g.printNeighbors(1);
    }
}