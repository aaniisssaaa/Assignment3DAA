import java.util.*;

/**
 * Implementation of Prim's algorithm for finding Minimum Spanning Tree (MST).
 * 
 * Algorithm Description:
 * Prim's algorithm grows the MST one vertex at a time, starting from an arbitrary vertex.
 * At each step, it adds the minimum weight edge that connects a vertex in the MST 
 * to a vertex outside the MST.
 * 
 * Time Complexity: O(E log V) using priority queue
 * Space Complexity: O(V + E)
 * 
 * @author Student
 * @version 1.0
 */
public class PrimMST {
    private final Graph g;
    public long ops = 0; // Counter for algorithmic operations
    
    /**
     * Constructor for Prim's MST algorithm.
     * 
     * @param g the input graph (must be connected)
     * @throws IllegalArgumentException if graph is null or empty
     */
    public PrimMST(Graph g) { 
        if (g == null || g.n <= 0) {
            throw new IllegalArgumentException("Graph cannot be null or empty");
        }
        this.g = g; 
    }

    /**
     * Executes Prim's algorithm to find the Minimum Spanning Tree.
     * 
     * Algorithm Steps:
     * 1. Start with an arbitrary vertex (vertex 0)
     * 2. Mark it as visited and add all its edges to priority queue
     * 3. While queue is not empty and MST is not complete:
     *    a. Extract minimum weight edge from queue
     *    b. If edge connects visited to unvisited vertex, add to MST
     *    c. Mark new vertex as visited and add its edges to queue
     * 
     * @return Result object containing MST edges, total cost, and performance metrics
     */
    public Result run() {
        long start = System.nanoTime();
        
        // Handle edge case: empty graph
        if (g.n == 0) {
            long time = (System.nanoTime() - start) / 1_000_000;
            return new Result(new ArrayList<>(), 0, 0, 0, 0, time);
        }
        
        // Handle edge case: single vertex
        if (g.n == 1) {
            long time = (System.nanoTime() - start) / 1_000_000;
            return new Result(new ArrayList<>(), 0, 1, g.edges.size(), 0, time);
        }
        
        boolean[] inMST = new boolean[g.n];  // Track vertices in MST
        List<Edge> mst = new ArrayList<>();  // MST edges
        long totalCost = 0;                  // Total MST cost
        
        // Priority queue to store edges by weight (min-heap)
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        
        // Step 1: Start with vertex 0
        inMST[0] = true;
        ops++; // Count vertex selection
        
        // Step 2: Add all edges from vertex 0 to priority queue
        for (Edge edge : g.adj.get(0)) {
            pq.offer(edge);
            ops++; // Count edge addition to queue
        }
        
        // Step 3: Build MST by adding minimum weight edges
        while (!pq.isEmpty() && mst.size() < g.n - 1) {
            Edge minEdge = pq.poll();
            ops++; // Count edge extraction
            
            int u = minEdge.u;
            int v = minEdge.v;
            
            // Determine which vertex is new (not in MST yet)
            int newVertex = -1;
            if (inMST[u] && !inMST[v]) {
                newVertex = v;
            } else if (!inMST[u] && inMST[v]) {
                newVertex = u;
            }
            // If both vertices are already in MST, skip this edge (would create cycle)
            
            ops++; // Count vertex checking operation
            
            if (newVertex != -1) {
                // Add edge to MST
                mst.add(minEdge);
                totalCost += minEdge.w;
                inMST[newVertex] = true;
                ops++; // Count MST addition
                
                // Add all edges from new vertex to priority queue
                for (Edge adjacentEdge : g.adj.get(newVertex)) {
                    int otherVertex = (adjacentEdge.u == newVertex) ? adjacentEdge.v : adjacentEdge.u;
                    // Only add edge if it connects to vertex not in MST
                    if (!inMST[otherVertex]) {
                        pq.offer(adjacentEdge);
                        ops++; // Count edge addition
                    }
                }
            }
        }
        
        long executionTime = (System.nanoTime() - start) / 1_000_000;
        
        // Verify MST completeness (should have exactly n-1 edges for connected graph)
        if (mst.size() != g.n - 1) {
            System.err.println("Warning: Graph may not be connected. MST has " + 
                             mst.size() + " edges, expected " + (g.n - 1));
        }
        
        return new Result(mst, totalCost, g.n, g.edges.size(), ops, executionTime);
    }
}
