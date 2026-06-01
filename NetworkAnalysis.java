import java.util.*;

public class NetworkAnalysis {

    private int vertices;
    private LinkedList<Integer>[] adjList;

    // Constructor
    NetworkAnalysis(int v) {
        vertices = v;
        adjList = new LinkedList[v + 1];

        for (int i = 0; i <= v; i++) {
            adjList[i] = new LinkedList<>();
        }
    }

    // Add edge
    void addEdge(int src, int dest) {
        adjList[src].add(dest);
        adjList[dest].add(src); // Undirected graph
    }

    // BFS Traversal
    void BFS(int start) {
        boolean[] visited = new boolean[vertices + 1];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : adjList[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }

    // DFS Traversal
    void DFSUtil(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int neighbor : adjList[node]) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    void DFS(int start) {
        boolean[] visited = new boolean[vertices + 1];
        DFSUtil(start, visited);
    }

    // Connectivity Check
    boolean isConnected() {
        boolean[] visited = new boolean[vertices + 1];

        Queue<Integer> queue = new LinkedList<>();
        queue.add(1);
        visited[1] = true;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adjList[node]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }

        for (int i = 1; i <= vertices; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        NetworkAnalysis network = new NetworkAnalysis(6);

        // Create Network
        network.addEdge(1, 2);
        network.addEdge(1, 3);
        network.addEdge(2, 4);
        network.addEdge(2, 5);
        network.addEdge(3, 6);

        System.out.println("=== COMMUNICATION NETWORK ANALYSIS ===\n");

        System.out.println("BFS Traversal:");
        network.BFS(1);

        System.out.println("\n");

        System.out.println("DFS Traversal:");
        network.DFS(1);

        System.out.println("\n");

        System.out.println("Network Connectivity:");

        if (network.isConnected()) {
            System.out.println("All Nodes Connected");
        } else {
            System.out.println("Network Disconnected");
        }

        System.out.println("\nPerformance Summary:");
        System.out.println("BFS Time : O(V+E)");
        System.out.println("DFS Time : O(V+E)");

        System.out.println("\nProgram Executed Successfully.");
    }
}