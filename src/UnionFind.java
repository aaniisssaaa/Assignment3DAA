import java.util.*;

/**
 * Union-Find (Disjoint Set Union) data structure implementation.
 * 
 * Used for efficient cycle detection in Kruskal's algorithm.
 * Supports two main operations:
 * - Find: determine which set an element belongs to
 * - Union: merge two sets into one
 * 
 * Optimizations implemented:
 * - Path compression in find operation
 * - Union by rank to keep trees balanced
 * 
 * Time Complexity: O(α(n)) per operation, where α is inverse Ackermann function
 * Space Complexity: O(n)
 * 
 * @author Student
 * @version 1.0
 */
public class UnionFind {
    private final int[] parent;  // parent[i] = parent of element i
    private final int[] rank;    // rank[i] = approximate depth of tree rooted at i
    public long ops = 0;         // Counter for operations (for algorithm analysis)
    
    /**
     * Initializes Union-Find structure for n elements.
     * Initially, each element is in its own set.
     * 
     * @param n number of elements (0 to n-1)
     * @throws IllegalArgumentException if n <= 0
     */
    public UnionFind(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Size must be positive");
        }
        
        parent = new int[n];
        rank = new int[n];
        
        // Initialize: each element is parent of itself
        for (int i = 0; i < n; i++) {
            parent[i] = i;  // Each element in separate set
            rank[i] = 0;    // Initial rank is 0
        }
    }
    
    /**
     * Finds the root (representative) of the set containing element x.
     * Uses path compression optimization: makes every node on the path
     * point directly to the root, flattening the tree structure.
     * 
     * @param x element to find root for
     * @return root of the set containing x
     * @throws IllegalArgumentException if x is out of bounds
     */
    public int find(int x) {
        if (x < 0 || x >= parent.length) {
            throw new IllegalArgumentException("Element out of bounds: " + x);
        }
        
        ops++; // Count find operation
        
        // Path compression: if x is not root, recursively find root
        // and make x point directly to root
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Recursive call with path compression
        }
        
        return parent[x];
    }
    
    /**
     * Unites the sets containing elements a and b.
     * Uses union by rank optimization: attaches smaller tree under root of larger tree.
     * 
     * @param a first element
     * @param b second element
     * @return true if union was performed (elements were in different sets),
     *         false if elements were already in same set
     * @throws IllegalArgumentException if a or b is out of bounds
     */
    public boolean union(int a, int b) {
        if (a < 0 || a >= parent.length || b < 0 || b >= parent.length) {
            throw new IllegalArgumentException("Element out of bounds");
        }
        
        ops++; // Count union operation
        
        // Find roots of both elements
        int rootA = find(a);
        int rootB = find(b);
        
        // If already in same set, no union needed
        if (rootA == rootB) {
            return false;
        }
        
        // Union by rank: attach smaller tree under root of larger tree
        if (rank[rootA] < rank[rootB]) {
            // Tree B is taller, make B parent of A
            parent[rootA] = rootB;
        } else if (rank[rootB] < rank[rootA]) {
            // Tree A is taller, make A parent of B  
            parent[rootB] = rootA;
        } else {
            // Same rank: make A parent of B and increase A's rank
            parent[rootB] = rootA;
            rank[rootA]++;
        }
        
        return true; // Union was performed
    }
    
    /**
     * Checks if two elements are in the same set.
     * 
     * @param a first element
     * @param b second element
     * @return true if a and b are in same set, false otherwise
     */
    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }
    
    /**
     * Gets the number of disjoint sets.
     * 
     * @return count of disjoint sets
     */
    public int getComponentCount() {
        Set<Integer> roots = new HashSet<>();
        for (int i = 0; i < parent.length; i++) {
            roots.add(find(i));
        }
        return roots.size();
    }
}
