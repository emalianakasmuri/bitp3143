package topic10.graph;

import java.util.Arrays;

/**
 * ShortestPathDemo checks ParallelBellmanFord against SequentialDijkstra,
 * first on the sample road map and then on a large random graph, and
 * times both methods on the large graph.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 * 
 */
public class ShortestPathDemo {

    /**
     * Prints the distances on the sample graph, then times and compares
     * both methods on a random graph of 200,000 vertices.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        // Part 1: the sample road map, small enough to check by hand.
        Graph small = GraphFactory.sampleGraph();
        System.out.println("Sample graph, source 0");
        System.out.println("Dijkstra:          "
                + Arrays.toString(SequentialDijkstra.distances(small, 0)));
        System.out.println("Parallel rounds:   "
                + Arrays.toString(ParallelBellmanFord.distances(small, 0))
                + " in " + ParallelBellmanFord.lastRounds() + " rounds");

        // Part 2: a large random graph, with warm-up runs first.
        Graph big = GraphFactory.randomGraph(200_000, 3, 7L);
        SequentialDijkstra.distances(big, 0);
        ParallelBellmanFord.distances(big, 0);

        long start = System.nanoTime();
        long[] dijkstra = SequentialDijkstra.distances(big, 0);
        long dijkstraMs = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        long[] parallel = ParallelBellmanFord.distances(big, 0);
        long parallelMs = (System.nanoTime() - start) / 1_000_000;

        // Report the timings and check that both methods agree.
        System.out.println();
        System.out.println("Random graph: " + big.vertexCount() + " vertices, "
                + big.edgeCount() + " edges");
        System.out.println("Dijkstra time:        " + dijkstraMs + " ms");
        System.out.println("Parallel rounds time: " + parallelMs + " ms ("
                + ParallelBellmanFord.lastRounds() + " rounds)");
        System.out.println("Same distances:       " + Arrays.equals(dijkstra, parallel));
    }
}
