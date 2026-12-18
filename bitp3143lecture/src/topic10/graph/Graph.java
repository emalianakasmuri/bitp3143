package topic10.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * Graph stores an undirected, weighted graph as adjacency lists.
 * Vertices are numbered 0 to n - 1. Each vertex keeps a list of the
 * edges that leave it, so the neighbours of any vertex can be found
 * quickly. Every algorithm in Topic 10 is built on this class.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class Graph {

    /** One list of edges for every vertex, indexed by vertex number. */
    private final List<List<Edge>> adjacency;

    /** The number of two-way edges (roads) added so far. */
    private int edgeCount;

    /**
     * Creates a graph with the given number of vertices and no edges.
     *
     * @param vertexCount the number of vertices, numbered 0 to n - 1
     */
    public Graph(int vertexCount) {
        adjacency = new ArrayList<>(vertexCount);

        // Give every vertex its own empty adjacency list.
        for (int v = 0; v < vertexCount; v++) {
            adjacency.add(new ArrayList<>());
        }
    }

    /**
     * Adds a two-way edge between u and v. The edge is stored in the
     * lists of both ends, which makes the graph undirected.
     *
     * @param u      one end of the edge
     * @param v      the other end of the edge
     * @param weight the cost of the edge, such as its length in km
     */
    public void addEdge(int u, int v, int weight) {
        adjacency.get(u).add(new Edge(v, weight));
        adjacency.get(v).add(new Edge(u, weight));
        edgeCount++;
    }

    /**
     * Returns the edges that leave vertex v.
     *
     * @param v the vertex whose neighbours are needed
     * @return the adjacency list of v
     */
    public List<Edge> neighbours(int v) {
        return adjacency.get(v);
    }

    /**
     * Returns the number of vertices in the graph.
     *
     * @return the vertex count
     */
    public int vertexCount() {
        return adjacency.size();
    }

    /**
     * Returns the number of two-way edges in the graph.
     *
     * @return the edge count
     */
    public int edgeCount() {
        return edgeCount;
    }
}
