import java.util.*;

/**
 * Graph representation for MST algorithms.
 * 
 * Supports both adjacency list and edge list representations:
 * - Edge list: for Kruskal's algorithm (needs all edges sorted)
 * - Adjacency list: for Prim's algorithm (needs neighbors of each vertex)
 * 
 * @author Student
 * @version 1.0
 */
public class Graph {
    /** Number of vertices in the graph */
    public final int n;
    
    /** List of all edges (used by Kruskal's algorithm) */
    public final List<Edge> edges = new ArrayList<>();
    
    /** Adjacency list representation (used by Prim's algorithm) */
    public final List<List<Edge>> adj;
    
    /**
     * Creates a graph with specified number of vertices.
     * 
     * @param n number of vertices (vertices are numbered 0 to n-1)
     * @throws IllegalArgumentException if n < 0
     */
    public Graph(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        
        this.n = n;
        adj = new ArrayList<>(n);
        
        // Initialize adjacency list for each vertex
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
    }
    
    /**
     * Adds an undirected edge to the graph.
     * Edge is added to both edge list and adjacency lists.
     * 
     * @param u first vertex (0 <= u < n)
     * @param v second vertex (0 <= v < n)  
     * @param w weight of the edge
     * @throws IllegalArgumentException if vertices are out of bounds or weight is negative
     */
    public void addEdge(int u, int v, long w) {
        // Validate input parameters
        if (u < 0 || u >= n || v < 0 || v >= n) {
            throw new IllegalArgumentException("Vertex indices must be between 0 and " + (n-1));
        }
        if (w < 0) {
            throw new IllegalArgumentException("Edge weight cannot be negative");
        }
        
        Edge edge = new Edge(u, v, w);
        
        // Add to edge list (for Kruskal's algorithm)
        edges.add(edge);
        
        // Add to adjacency lists of both vertices (undirected graph)
        adj.get(u).add(edge);
        adj.get(v).add(edge);
    }
    
    /**
     * Gets the degree (number of incident edges) of a vertex.
     * 
     * @param vertex the vertex
     * @return number of edges incident to the vertex
     * @throws IllegalArgumentException if vertex is out of bounds
     */
    public int getDegree(int vertex) {
        if (vertex < 0 || vertex >= n) {
            throw new IllegalArgumentException("Vertex index out of bounds");
        }
        return adj.get(vertex).size();
    }
    
    /**
     * Checks if the graph is connected using DFS.
     * A graph is connected if there's a path between every pair of vertices.
     * 
     * @return true if graph is connected, false otherwise
     */
    public boolean isConnected() {
        if (n <= 1) return true;
        
        boolean[] visited = new boolean[n];
        dfs(0, visited);
        
        // Check if all vertices were visited
        for (boolean v : visited) {
            if (!v) return false;
        }
        return true;
    }
    
    /**
     * Depth-first search helper method for connectivity check.
     * 
     * @param vertex current vertex
     * @param visited array tracking visited vertices
     */
    private void dfs(int vertex, boolean[] visited) {
        visited[vertex] = true;
        
        for (Edge edge : adj.get(vertex)) {
            int neighbor = (edge.u == vertex) ? edge.v : edge.u;
            if (!visited[neighbor]) {
                dfs(neighbor, visited);
            }
        }
    }
    
    /**
     * Returns string representation of the graph.
     * 
     * @return string showing vertices, edges, and adjacency information
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph: ").append(n).append(" vertices, ").append(edges.size()).append(" edges\n");
        
        for (int i = 0; i < n; i++) {
            sb.append("Vertex ").append(i).append(": ");
            for (Edge edge : adj.get(i)) {
                int neighbor = (edge.u == i) ? edge.v : edge.u;
                sb.append(neighbor).append("(").append(edge.w).append(") ");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
}
