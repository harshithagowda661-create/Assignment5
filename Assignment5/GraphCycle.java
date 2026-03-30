package Assignment5;
import java.util.*;
public class GraphCycle {
    int V;
    ArrayList<ArrayList<Integer>> adj;

    // Constructor
    GraphCycle(int V) {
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

    // DFS function to detect cycle
    boolean hasCycle(int node, boolean[] visited, int parent) {
        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                if (hasCycle(neighbor, visited, node))
                    return true;
            } else if (neighbor != parent) {
                return true; // cycle found
            }
        }
        return false;
    }

    // Check cycle in graph
    boolean detectCycle() {
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (hasCycle(i, visited, -1))
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        GraphCycle g = new GraphCycle(4);

        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 0); // creates cycle
        g.addEdge(2, 3);

        if (g.detectCycle())
            System.out.println("Graph contains a cycle");
        else
            System.out.println("Graph does not contain a cycle");
    }
}