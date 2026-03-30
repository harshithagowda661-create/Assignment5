package Assignment5;
import java.util.*;
public class ConnectedComponents {
    int V;
    ArrayList<ArrayList<Integer>> adj;

    // Constructor
    ConnectedComponents(int V) {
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

    // DFS function
    void DFS(int node, boolean[] visited) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                DFS(neighbor, visited);
            }
        }
    }

    // Count connected components
    int countComponents() {
        boolean[] visited = new boolean[V];
        int count = 0;

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                DFS(i, visited);
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        ConnectedComponents g = new ConnectedComponents(5);

        g.addEdge(0, 1);
        g.addEdge(1, 2);
        // 3 and 4 are separate component

        System.out.println("Number of connected components: " + g.countComponents());
    }
}