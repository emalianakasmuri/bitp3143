package topic10.graph;

/**
 * Edge represents one road in the road map: a connection from a vertex
 * to a target vertex, with a weight such as the distance in kilometres.
 * Each entry in an adjacency list is one Edge object.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class Edge {

    /** The vertex at the other end of this edge. */
    private final int target;

    /** The cost of travelling along this edge, such as its length in km. */
    private final int weight;

    /**
     * Creates an edge that leads to the given target vertex.
     *
     * @param target the vertex at the other end of the edge
     * @param weight the cost of the edge, such as its length in km
     */
    public Edge(int target, int weight) {
        this.target = target;
        this.weight = weight;
    }

    /**
     * Returns the vertex at the other end of this edge.
     *
     * @return the target vertex number
     */
    public int getTarget() {
        return target;
    }

    /**
     * Returns the weight of this edge.
     *
     * @return the edge weight, such as its length in km
     */
    public int getWeight() {
        return weight;
    }
}
