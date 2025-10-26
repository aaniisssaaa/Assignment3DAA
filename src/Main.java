//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.File;

/**
 * Main class for MST (Minimum Spanning Tree) algorithms comparison.
 * 
 * This program implements and compares Prim's and Kruskal's algorithms
 * for finding the Minimum Spanning Tree, specifically designed for
 * optimizing city transportation networks.
 * 
 * Assignment 3: Optimization of a City Transportation Network
 * 
 * Features:
 * - JSON input file support
 * - Comprehensive performance analysis
 * - Detailed algorithm comparison
 * - Error handling and validation
 * 
 * @author Student
 * @version 1.0
 */
public class Main {
    
    /**
     * Main method to run MST algorithms comparison.
     * 
     * Usage: java Main [graph_file.json]
     * If no file specified, uses default "data/graph.json"
     * 
     * @param args command line arguments, first argument should be path to JSON graph file
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("MST ALGORITHMS COMPARISON - CITY TRANSPORTATION NETWORK OPTIMIZATION");
        System.out.println("=".repeat(80));
        
        try {
            // Determine input file
            File inputFile = new File("data/graph.json");
            if (args.length > 0) {
                inputFile = new File(args[0]);
            }
            
            System.out.println("📁 Reading graph from: " + inputFile.getAbsolutePath());
            
            // Validate file existence
            if (!inputFile.exists()) {
                System.err.println("❌ Error: Input file not found: " + inputFile.getAbsolutePath());
                System.err.println("💡 Usage: java Main [graph_file.json]");
                System.exit(1);
            }
            
            // Read and validate graph
            Graph graph = JsonGraphReader.read(inputFile);
            System.out.println("📊 Graph loaded successfully!");
            System.out.println("   Vertices: " + graph.n + ", Edges: " + graph.edges.size());
            
            // Check connectivity
            if (graph.n > 1 && !graph.isConnected()) {
                System.err.println("⚠️  Warning: Graph is not connected. MST may be incomplete.");
            }
            
            System.out.println("\n" + "-".repeat(60));
            System.out.println("RUNNING ALGORITHMS");
            System.out.println("-".repeat(60));
            
            // Run Prim's Algorithm
            System.out.println("\n🌲 Executing Prim's Algorithm...");
            PrimMST primAlgorithm = new PrimMST(graph);
            Result primResult = primAlgorithm.run();
            
            // Run Kruskal's Algorithm  
            System.out.println("🌲 Executing Kruskal's Algorithm...");
            KruskalMST kruskalAlgorithm = new KruskalMST(graph);
            Result kruskalResult = kruskalAlgorithm.run();
            
            // Display Results
            System.out.println("\n" + "=".repeat(60));
            System.out.println("ALGORITHM COMPARISON RESULTS");
            System.out.println("=".repeat(60));
            
            displayComparisonTable(primResult, kruskalResult);
            
            // Verify correctness
            System.out.println("\n📋 CORRECTNESS VERIFICATION:");
            System.out.println("✓ MST costs equal: " + (primResult.totalCost == kruskalResult.totalCost));
            System.out.println("✓ Prim MST valid: " + primResult.isValidMST());
            System.out.println("✓ Kruskal MST valid: " + kruskalResult.isValidMST());
            
            // Performance Analysis
            displayPerformanceAnalysis(primResult, kruskalResult, graph);
            
            // Display MST details
            displayMSTDetails(primResult, kruskalResult);
            
            // Summary and recommendations
            displayRecommendations(primResult, kruskalResult, graph);
            
        } catch (Exception ex) {
            System.err.println("❌ Error occurred during execution:");
            ex.printStackTrace();
            System.exit(1);
        }
    }
    
    /**
     * Displays a formatted comparison table of algorithm results.
     */
    private static void displayComparisonTable(Result primResult, Result kruskalResult) {
        System.out.println("\n📊 PERFORMANCE COMPARISON TABLE:");
        System.out.println("+" + "-".repeat(78) + "+");
        System.out.printf("| %-12s | %-8s | %-10s | %-12s | %-12s | %-8s |\n", 
            "Algorithm", "MST Cost", "Time (ms)", "Operations", "Efficiency", "Valid");
        System.out.println("+" + "-".repeat(78) + "+");
        
        System.out.printf("| %-12s | %-8d | %-10d | %-12d | %-12.2f | %-8s |\n",
            "Prim's", primResult.totalCost, primResult.timeMs, primResult.ops, 
            primResult.getEfficiencyRatio(), primResult.isValidMST() ? "✓" : "✗");
            
        System.out.printf("| %-12s | %-8d | %-10d | %-12d | %-12.2f | %-8s |\n",
            "Kruskal's", kruskalResult.totalCost, kruskalResult.timeMs, kruskalResult.ops,
            kruskalResult.getEfficiencyRatio(), kruskalResult.isValidMST() ? "✓" : "✗");
            
        System.out.println("+" + "-".repeat(78) + "+");
    }
    
    /**
     * Displays detailed performance analysis.
     */
    private static void displayPerformanceAnalysis(Result primResult, Result kruskalResult, Graph graph) {
        System.out.println("\n⚡ PERFORMANCE ANALYSIS:");
        
        // Operation efficiency comparison
        double primEfficiency = primResult.getEfficiencyRatio();
        double kruskalEfficiency = kruskalResult.getEfficiencyRatio();
        String moreEfficient = primEfficiency < kruskalEfficiency ? "Prim's" : "Kruskal's";
        double improvement = Math.abs(primEfficiency - kruskalEfficiency) / Math.max(primEfficiency, kruskalEfficiency) * 100;
        
        System.out.printf("• Operation Efficiency: %s is %.1f%% more efficient\n", moreEfficient, improvement);
        System.out.printf("• Graph Density: %.2f (edges/max_possible = %d/%d)\n", 
            (double) graph.edges.size() / (graph.n * (graph.n - 1) / 2.0), 
            graph.edges.size(), graph.n * (graph.n - 1) / 2);
        
        // Time comparison
        if (Math.abs(primResult.timeMs - kruskalResult.timeMs) <= 1) {
            System.out.println("• Time Performance: Both algorithms show similar execution time (< 1ms difference)");
        } else {
            String faster = primResult.timeMs < kruskalResult.timeMs ? "Prim's" : "Kruskal's";
            System.out.printf("• Time Performance: %s is faster by %d ms\n", 
                faster, Math.abs(primResult.timeMs - kruskalResult.timeMs));
        }
    }
    
    /**
     * Displays MST edge details for both algorithms.
     */
    private static void displayMSTDetails(Result primResult, Result kruskalResult) {
        System.out.println("\n🔍 MST STRUCTURE DETAILS:");
        
        System.out.println("\nPrim's MST Edges:");
        displayEdgeList(primResult.mstEdges);
        
        System.out.println("\nKruskal's MST Edges:");
        displayEdgeList(kruskalResult.mstEdges);
        
        // Check if MST structures are identical
        boolean sameStructure = primResult.mstEdges.size() == kruskalResult.mstEdges.size() &&
                                primResult.mstEdges.containsAll(kruskalResult.mstEdges);
        
        System.out.println("\n🔄 Structure Comparison:");
        System.out.println("• Same MST structure: " + (sameStructure ? "Yes" : "No"));
        System.out.println("• Average edge weight (Prim): " + String.format("%.2f", primResult.getAverageEdgeWeight()));
        System.out.println("• Average edge weight (Kruskal): " + String.format("%.2f", kruskalResult.getAverageEdgeWeight()));
    }
    
    /**
     * Helper method to display edge list in a readable format.
     */
    private static void displayEdgeList(java.util.List<Edge> edges) {
        if (edges.isEmpty()) {
            System.out.println("  (No edges - single vertex or empty graph)");
            return;
        }
        
        for (int i = 0; i < edges.size(); i++) {
            if (i > 0 && i % 4 == 0) System.out.println(); // New line every 4 edges
            System.out.printf("  %s", edges.get(i));
            if (i < edges.size() - 1) System.out.print(",");
        }
        System.out.println();
    }
    
    /**
     * Displays algorithm selection recommendations based on results.
     */
    private static void displayRecommendations(Result primResult, Result kruskalResult, Graph graph) {
        System.out.println("\n💡 ALGORITHM SELECTION RECOMMENDATIONS:");
        
        double density = (double) graph.edges.size() / (graph.n * (graph.n - 1) / 2.0);
        boolean isDense = density > 0.5;
        boolean primMoreEfficient = primResult.getEfficiencyRatio() < kruskalResult.getEfficiencyRatio();
        
        System.out.println("\nFor this graph:");
        System.out.printf("• Graph type: %s (density = %.2f)\n", isDense ? "Dense" : "Sparse", density);
        System.out.printf("• Recommended algorithm: %s\n", primMoreEfficient ? "Prim's Algorithm" : "Kruskal's Algorithm");
        
        System.out.println("\nGeneral guidelines:");
        System.out.println("• Dense graphs (many edges): Prefer Prim's Algorithm");
        System.out.println("• Sparse graphs (few edges): Consider Kruskal's Algorithm");  
        System.out.println("• Adjacency list representation: Favor Prim's Algorithm");
        System.out.println("• Edge list representation: Favor Kruskal's Algorithm");
        System.out.println("• Real-time applications: Consider Prim's for incremental updates");
        System.out.println("• Parallel processing: Kruskal's sorting can be parallelized");
        
        System.out.println("\n✅ Analysis complete! Check report_template.md for detailed findings.");
        System.out.println("=".repeat(80));
    }
}