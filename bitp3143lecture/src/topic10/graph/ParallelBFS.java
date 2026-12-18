package topic10.graph;

import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.atomic.AtomicIntegerArray;

/**
 * ParallelBFS runs level-synchronous breadth-first search. Each level
 * is expanded in parallel by a FrontierTask on the common Fork/Join
 * pool, while the levels themselves run one after another.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class ParallelBFS {

    /**
     * Finds the level of every vertex, using every core of the machine.
     *
     * @param g      the graph to search
     * @param source the vertex to start from
     * @return level[v] for every vertex v, or -1 if v cannot be reached
     */
    public static int[] levels(Graph g, int source) {
        // An atomic array lets workers claim vertices safely.
        int n = g.vertexCount();
        AtomicIntegerArray level = new AtomicIntegerArray(n);
        for (int v = 0; v < n; v++) {
            level.set(v, -1);
        }
        level.set(source, 0);

        int[] frontier = {source};
        int depth = 0;
        ForkJoinPool pool = ForkJoinPool.commonPool();

        // One pass per level; invoke() returns when the level is done.
        while (frontier.length > 0) {
            FrontierTask task = new FrontierTask(g, frontier, 0,
                    frontier.length, level, depth + 1);
            List<Integer> next = pool.invoke(task);
            frontier = next.stream().mapToInt(Integer::intValue).toArray();
            depth++;
        }

        // Copy the levels into a plain int array for the caller.
        int[] result = new int[n];
        for (int v = 0; v < n; v++) {
            result[v] = level.get(v);
        }
        return result;
    }
}
