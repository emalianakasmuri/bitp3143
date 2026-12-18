package topic10.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * SequentialBFS runs breadth-first search (BFS) on one thread, one
 * frontier (level) at a time. It is the baseline for ParallelBFS.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class SequentialBFS {

    /**
     * Finds the level of every vertex: the smallest number of edges on
     * any path from the source.
     *
     * @param g      the graph to search
     * @param source the vertex to start from
     * @return level[v] for every vertex v, or -1 if v cannot be reached
     */
    public static int[] levels(Graph g, int source) {
        // -1 marks a vertex that has not been visited yet.
        int[] level = new int[g.vertexCount()];
        Arrays.fill(level, -1);
        level[source] = 0;

        // The first frontier holds only the source, at level 0.
        List<Integer> frontier = new ArrayList<>();
        frontier.add(source);
        int depth = 0;

        // Each pass of this loop builds the next level.
        while (!frontier.isEmpty()) {
            List<Integer> next = new ArrayList<>();
            for (int u : frontier) {
                for (Edge e : g.neighbours(u)) {
                    int v = e.getTarget();
                    // Visit v only if no earlier vertex has found it.
                    if (level[v] == -1) {
                        level[v] = depth + 1;
                        next.add(v);
                    }
                }
            }
            // The new vertices become the frontier of the next level.
            frontier = next;
            depth++;
        }
        return level;
    }
}
