package topic10.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.atomic.AtomicIntegerArray;

/**
 * FrontierTask expands one slice of a BFS frontier with the Fork/Join
 * framework. Large slices are split in half; small slices are expanded
 * with a plain loop. The task returns the vertices that it claimed for
 * the next level.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class FrontierTask extends RecursiveTask<List<Integer>> {

    /** Slices with this many frontier vertices or fewer are not split. */
    private static final int THRESHOLD = 1_000;

    /** The graph being searched. */
    private final Graph graph;

    /** The current frontier, shared read-only by every task. */
    private final int[] frontier;

    /** The first index of this task's slice (inclusive). */
    private final int low;

    /** The end of this task's slice (exclusive). */
    private final int high;

    /** The shared level of every vertex; -1 means not yet visited. */
    private final AtomicIntegerArray level;

    /** The level number given to newly found vertices. */
    private final int nextDepth;

    /**
     * Creates a task for the slice frontier[low..high).
     *
     * @param graph     the graph being searched
     * @param frontier  the current frontier
     * @param low       the first index of the slice (inclusive)
     * @param high      the end of the slice (exclusive)
     * @param level     the shared level array
     * @param nextDepth the level to give newly found vertices
     */
    public FrontierTask(Graph graph, int[] frontier, int low, int high,
                        AtomicIntegerArray level, int nextDepth) {
        this.graph = graph;
        this.frontier = frontier;
        this.low = low;
        this.high = high;
        this.level = level;
        this.nextDepth = nextDepth;
    }

    /**
     * Expands this slice of the frontier.
     *
     * @return the vertices that this task claimed for the next level
     */
    @Override
    protected List<Integer> compute() {
        // Small slice: expand it directly with a plain loop.
        if (high - low <= THRESHOLD) {
            List<Integer> found = new ArrayList<>();
            for (int i = low; i < high; i++) {
                for (Edge e : graph.neighbours(frontier[i])) {
                    int v = e.getTarget();
                    // Only one thread can change -1 to nextDepth.
                    if (level.compareAndSet(v, -1, nextDepth)) {
                        found.add(v);
                    }
                }
            }
            return found;
        }
        // Large slice: split it in half.
        int mid = (low + high) >>> 1;
        FrontierTask left = new FrontierTask(graph, frontier, low, mid,
                level, nextDepth);
        FrontierTask right = new FrontierTask(graph, frontier, mid, high,
                level, nextDepth);
        // Fork the left half, compute the right half here, then join.
        left.fork();
        List<Integer> result = right.compute();
        result.addAll(left.join());
        return result;
    }
}
