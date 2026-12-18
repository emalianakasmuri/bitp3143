package topic10.graph;

import java.util.Random;

/**
 * GraphFactory builds the graphs used in Topic 10: a small sample road
 * map that can be traced by hand, and a large random road map for
 * timing the sequential and parallel algorithms.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class GraphFactory {

    /**
     * Builds the eight-vertex sample road map shown in Figure 10.1.
     * Each call to addEdge() adds one road and its length in km.
     *
     * @return the sample graph with 8 vertices and 11 edges
     */
    public static Graph sampleGraph() {
        Graph g = new Graph(8);
        g.addEdge(0, 1, 4);
        g.addEdge(0, 2, 2);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 5);
        g.addEdge(2, 3, 8);
        g.addEdge(2, 4, 10);
        g.addEdge(3, 5, 2);
        g.addEdge(4, 5, 3);
        g.addEdge(4, 6, 6);
        g.addEdge(5, 7, 6);
        g.addEdge(6, 7, 1);
        return g;
    }

    /**
     * Builds a large connected graph for timing. A ring first joins
     * every vertex to the next one, so every vertex can be reached.
     * Each vertex then gets extra edges to random vertices nearby,
     * with random weights from 1 to 20.
     *
     * @param vertexCount         the number of vertices
     * @param extraEdgesPerVertex the extra random edges for each vertex
     * @param seed                the random seed, so runs are repeatable
     * @return the random graph
     */
    public static Graph randomGraph(int vertexCount, int extraEdgesPerVertex, long seed) {
        Random random = new Random(seed);
        Graph g = new Graph(vertexCount);

        // Ring: join each vertex to the next, and the last back to 0.
        for (int v = 0; v < vertexCount; v++) {
            g.addEdge(v, (v + 1) % vertexCount, 1 + random.nextInt(20));
        }

        // Extra edges stay within a short reach, like local roads.
        int reach = Math.max(2, vertexCount / 50);
        for (int v = 0; v < vertexCount; v++) {
            for (int k = 0; k < extraEdgesPerVertex; k++) {
                int target = (v + 2 + random.nextInt(reach)) % vertexCount;
                g.addEdge(v, target, 1 + random.nextInt(20));
            }
        }
        return g;
    }
}
