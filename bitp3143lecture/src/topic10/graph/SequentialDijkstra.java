package topic10.graph;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * SequentialDijkstra finds single-source shortest paths with Dijkstra's
 * algorithm on one thread. It always settles the closest unsettled
 * vertex next, one vertex at a time.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class SequentialDijkstra {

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
        long[] dist = new long[g.vertexCount()];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[source] = 0;

        // Each entry is {distance, vertex}, ordered by distance.
        PriorityQueue<long[]> queue =
                new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        queue.add(new long[] {0, source});

        while (!queue.isEmpty()) {
            // Take the closest vertex that is still waiting.
            long[] entry = queue.poll();
            int u = (int) entry[1];
            if (entry[0] > dist[u]) {
                continue; // an old, longer entry for u
            }
            // Relax every edge of u.
            for (Edge e : g.neighbours(u)) {
                long candidate = dist[u] + e.getWeight();
                if (candidate < dist[e.getTarget()]) {
                    dist[e.getTarget()] = candidate;
                    queue.add(new long[] {candidate, e.getTarget()});
                }
            }
        }
        return dist;
    }
}
