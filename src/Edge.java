/**
 * Edge class represents a weighted edge in a graph.
 * Used for MST algorithms implementation.
 * 
 * @author Student
 * @version 1.0
 */
public class Edge implements Comparable<Edge> {
    /** Source vertex */
    public final int u;
    /** Destination vertex */
    public final int v;
    /** Weight of the edge */
    public final long w;

    public Edge(int u, int v, long w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public int compareTo(Edge o) {
        return Long.compare(this.w, o.w);
    }

    @Override
    public String toString() {
        return String.format("(%d - %d : %d)", u, v, w);
    }
}
