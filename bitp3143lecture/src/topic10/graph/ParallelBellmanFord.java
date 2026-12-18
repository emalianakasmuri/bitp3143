package topic10.graph;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * ParallelBellmanFord finds single-source shortest paths in rounds, in
 * the style of the Bellman-Ford algorithm. Within each round, every
 * vertex reads the previous round's distances and writes only its own
 * new distance (double buffering), so the round runs in parallel
 * without locks.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class ParallelBellmanFord {

    /** The number of rounds used by the most recent call. */
    private static int lastRounds;

    /**
     * Finds the shortest distance from the source to every vertex.
     *
     * @param g      the weighted graph
     * @param source the vertex to start from
     * @return dist[v] for every vertex v, or Long.MAX_VALUE if v cannot
     *         be reached
     */
    public static long[] distances(Graph g, int source) {
        // Every distance starts at "infinity", except the source.
        int n = g.vertexCount();
        long[] current = new long[n];
        Arrays.fill(current, Long.MAX_VALUE);
        current[source] = 0;

        int rounds = 0;
        boolean changed = true;
        // Stop when a round changes nothing, or after n - 1 rounds.
        while (changed && rounds < n - 1) {
            long[] previous = current;
            long[] next = new long[n];

            // One round: every vertex v is relaxed in parallel.
            IntStream.range(0, n).parallel().forEach(v -> {
                long best = previous[v];
                for (Edge e : g.neighbours(v)) {
                    long d = previous[e.getTarget()];
                    if (d != Long.MAX_VALUE && d + e.getWeight() < best) {
                        best = d + e.getWeight();
                    }
                }
                next[v] = best; // v writes only its own slot
            });

            changed = !Arrays.equals(previous, next);
            current = next;
            rounds++;
        }
        lastRounds = rounds;
        return current;
    }

    /**
     * Returns the number of rounds used by the last call to distances().
     *
     * @return the round count, including the final round with no change
     */
    public static int lastRounds() {
        return lastRounds;
    }
}
