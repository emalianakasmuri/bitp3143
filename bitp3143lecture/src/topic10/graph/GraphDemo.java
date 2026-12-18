package topic10.graph;

/**
 * GraphDemo prints the size and the adjacency list of the sample road
 * map, so the stored graph can be compared with Figures 10.1 and 10.2.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class GraphDemo {

    /**
     * Builds the sample graph and prints one adjacency list per line,
     * in the form neighbour(weight).
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Graph g = GraphFactory.sampleGraph();
        System.out.println("Vertices: " + g.vertexCount() + ", edges: " + g.edgeCount());

        // Print each vertex followed by its neighbours and edge weights.
        for (int v = 0; v < g.vertexCount(); v++) {
            StringBuilder line = new StringBuilder(v + " -> ");
            for (Edge e : g.neighbours(v)) {
                line.append(e.getTarget()).append("(").append(e.getWeight()).append(") ");
            }
            System.out.println(line.toString().trim());
        }
    }
}
