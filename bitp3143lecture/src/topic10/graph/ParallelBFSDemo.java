package topic10.graph;

import java.util.Arrays;

/**
 * ParallelBFSDemo compares sequential and parallel BFS on a large
 * random graph. It times both versions and checks that they find the
 * same level for every vertex.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class ParallelBFSDemo {

    /**
     * Builds the graph, warms up both versions, then times and compares
     * a second run of each.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Graph g = GraphFactory.randomGraph(1_000_000, 3, 42L);
        System.out.println("Vertices: " + g.vertexCount()
                + ", edges: " + g.edgeCount());

        // Warm-up runs let the JIT compiler optimise both versions.
        SequentialBFS.levels(g, 0);
        ParallelBFS.levels(g, 0);

        // Time the sequential version.
        long start = System.nanoTime();
        int[] seq = SequentialBFS.levels(g, 0);
        long seqMs = (System.nanoTime() - start) / 1_000_000;

        // Time the parallel version.
        start = System.nanoTime();
        int[] par = ParallelBFS.levels(g, 0);
        long parMs = (System.nanoTime() - start) / 1_000_000;

        // Report the results and check that both versions agree.
        int maxLevel = Arrays.stream(par).max().getAsInt();
        System.out.println("Levels reached:      " + (maxLevel + 1));
        System.out.println("Sequential BFS time: " + seqMs + " ms");
        System.out.println("Parallel BFS time:   " + parMs + " ms");
        System.out.println("Same levels:         " + Arrays.equals(seq, par));
    }
}
