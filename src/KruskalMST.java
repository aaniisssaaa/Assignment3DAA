import java.util.*;

/**
 * Implementation of Kruskal's algorithm for finding Minimum Spanning Tree (MST).
 * 
 * Algorithm Description:
 * Kruskal's algorithm processes edges in order of increasing weight.
 * It uses Union-Find data structure to detect cycles and builds MST by
 * adding edges that don't create cycles.
 * 
 * Time Complexity: O(E log E) for sorting edges + O(E α(V)) for Union-Find operations
 * Overall: O(E log E) since log E = log V for connected graphs
 * Space Complexity: O(V + E)
 * 
 * @author Student
 * @version 1.0
 */
public class KruskalMST {
    private final Graph g;
    public long ops = 0; // Counter for algorithmic operations
    
    /**
     * Constructor for Kruskal's MST algorithm.
     * 
     * @param g the input graph (must be connected)
     * @throws IllegalArgumentException if graph is null or empty
     */
    public KruskalMST(Graph g) { 
        if (g == null || g.n <= 0) {
            throw new IllegalArgumentException("Graph cannot be null or empty");
        }
        this.g = g; 
    }

    /**
     * Executes Kruskal's algorithm to find the Minimum Spanning Tree.
     * 
     * Algorithm Steps:
     * 1. Sort all edges by weight in ascending order
     * 2. Initialize Union-Find structure for cycle detection
     * 3. For each edge in sorted order:
     *    a. Check if adding edge creates cycle using Union-Find
     *    b. If no cycle, add edge to MST and union the components
     *    c. Stop when MST has n-1 edges
     * 
     * @return Result object containing MST edges, total cost, and performance metrics
     */
    public Result run() {
        long start = System.nanoTime();
        
        // Handle edge cases
        if (g.n == 0) {
            long time = (System.nanoTime() - start) / 1_000_000;
            return new Result(new ArrayList<>(), 0, 0, 0, 0, time);
        }
        
        if (g.n == 1) {
            long time = (System.nanoTime() - start) / 1_000_000;
            return new Result(new ArrayList<>(), 0, 1, g.edges.size(), 0, time);
        }
        
        List<Edge> mst = new ArrayList<>();        // MST edges
        long totalCost = 0;                        // Total MST cost
        UnionFind unionFind = new UnionFind(g.n);  // Cycle detection structure
        
        // Step 1: Create copy of edges and sort by weight
        List<Edge> sortedEdges = new ArrayList<>(g.edges);
        Collections.sort(sortedEdges); // O(E log E)
        
        // Count sorting operations (approximate)
        if (!sortedEdges.isEmpty()) {
            ops += sortedEdges.size() * (long)(Math.log(sortedEdges.size()) / Math.log(2));
        }
        
        // Step 2: Process edges in order of increasing weight
        for (Edge edge : sortedEdges) {
            ops++; // Count edge processing
            
            // Step 3: Check if edge creates cycle using Union-Find
            // If vertices are in different components, union them
            if (unionFind.union(edge.u, edge.v)) {
                // No cycle detected - add edge to MST
                mst.add(edge);
                totalCost += edge.w;
                ops++; // Count MST addition
                
                // Optimization: stop when MST is complete
                if (mst.size() == g.n - 1) {
                    break;
                }
            }
            // If union returns false, edge would create cycle - skip it
        }
        
        long executionTime = (System.nanoTime() - start) / 1_000_000;
        
        // Add Union-Find operations to total count
        ops += unionFind.ops;
        
        // Verify MST completeness
        if (mst.size() != g.n - 1) {
            System.err.println("Warning: Graph may not be connected. MST has " + 
                             mst.size() + " edges, expected " + (g.n - 1));
        }
        
        return new Result(mst, totalCost, g.n, g.edges.size(), ops, executionTime);
    }
    
    /**
     * Validates that the result is a valid MST.
     * Checks if result has exactly n-1 edges and connects all vertices.
     * 
     * @param result the MST result to validate
     * @return true if result represents a valid MST
     */
    public boolean validateMST(Result result) {
        if (result.mstEdges.size() != g.n - 1) return false;
        
        // Check connectivity using Union-Find
        UnionFind uf = new UnionFind(g.n);
        for (Edge edge : result.mstEdges) {
            uf.union(edge.u, edge.v);
        }
        
        // All vertices should be in same component
        int root = uf.find(0);
        for (int i = 1; i < g.n; i++) {
            if (uf.find(i) != root) return false;
        }
        
        return true;
    }
}
