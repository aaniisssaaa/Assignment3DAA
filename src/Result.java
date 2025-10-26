import java.util.*;

/**
 * Container class for MST algorithm results and performance metrics.
 * 
 * Stores both the computed MST and detailed performance analysis data
 * for comparison between different algorithms.
 * 
 * @author Student  
 * @version 1.0
 */
public class Result {
    /** List of edges forming the Minimum Spanning Tree */
    public final List<Edge> mstEdges;
    
    /** Total weight/cost of the MST */
    public final long totalCost;
    
    /** Number of vertices in original graph */
    public final int vertices;
    
    /** Number of edges in original graph */
    public final int edges;
    
    /** Number of key algorithmic operations performed */
    public final long ops;
    
    /** Execution time in milliseconds */
    public final long timeMs;
    
    /**
     * Creates a new Result object with MST data and performance metrics.
     * 
     * @param mstEdges list of edges in the computed MST
     * @param totalCost total weight of the MST
     * @param vertices number of vertices in original graph
     * @param edges number of edges in original graph  
     * @param ops number of key operations performed by algorithm
     * @param timeMs execution time in milliseconds
     */
    public Result(List<Edge> mstEdges, long totalCost, int vertices, int edges, long ops, long timeMs) {
        this.mstEdges = new ArrayList<>(mstEdges); // Defensive copy
        this.totalCost = totalCost;
        this.vertices = vertices;
        this.edges = edges;
        this.ops = ops;
        this.timeMs = timeMs;
    }
    
    /**
     * Validates that this result represents a valid MST.
     * 
     * @return true if MST has correct number of edges for connected graph
     */
    public boolean isValidMST() {
        return vertices <= 1 || mstEdges.size() == vertices - 1;
    }
    
    /**
     * Calculates the efficiency ratio (operations per edge in original graph).
     * Lower values indicate more efficient algorithms.
     * 
     * @return operations per edge, or 0 if no edges
     */
    public double getEfficiencyRatio() {
        return edges > 0 ? (double) ops / edges : 0.0;
    }
    
    /**
     * Gets the average edge weight in the MST.
     * 
     * @return average MST edge weight, or 0 if no edges
     */
    public double getAverageEdgeWeight() {
        return mstEdges.size() > 0 ? (double) totalCost / mstEdges.size() : 0.0;
    }
    
    /**
     * Returns formatted string representation of the result.
     * 
     * @return multi-line string with MST details and performance metrics
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MST Result:\n");
        sb.append("  Vertices: ").append(vertices).append("\n");
        sb.append("  Original Edges: ").append(edges).append("\n");
        sb.append("  MST Edges: ").append(mstEdges.size()).append("\n");
        sb.append("  Total Cost: ").append(totalCost).append("\n");
        sb.append("  Operations: ").append(ops).append("\n");
        sb.append("  Time (ms): ").append(timeMs).append("\n");
        sb.append("  Efficiency Ratio: ").append(String.format("%.2f", getEfficiencyRatio())).append("\n");
        sb.append("  Avg Edge Weight: ").append(String.format("%.2f", getAverageEdgeWeight())).append("\n");
        sb.append("  Valid MST: ").append(isValidMST()).append("\n");
        
        if (!mstEdges.isEmpty()) {
            sb.append("  MST Edges: ");
            for (int i = 0; i < mstEdges.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(mstEdges.get(i));
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * Creates a summary string suitable for tabular output.
     * 
     * @param algorithmName name of the algorithm that produced this result
     * @return single-line summary string
     */
    public String toSummaryString(String algorithmName) {
        return String.format("%-10s | Cost: %-6d | Time: %-4dms | Ops: %-6d | Efficiency: %.2f",
            algorithmName, totalCost, timeMs, ops, getEfficiencyRatio());
    }
}
