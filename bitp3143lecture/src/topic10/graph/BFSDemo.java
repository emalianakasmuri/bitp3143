package topic10.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * BFSDemo runs sequential BFS on the sample road map from vertex 0 and
 * prints the vertices found at each level, as in Figure 10.4.
 *
 * @author Emaliana Kasmuri FTMK, UTeM
 * for BITP 3143 Distributed and Parallel Application Development
 */
public class BFSDemo {

    /**
     * Runs SequentialBFS and prints one frontier per line.
     *
     * @param args not used
     */
    public static void main(String[] args) {
    	
        Graph g = GraphFactory.sampleGraph();
        int[] level = SequentialBFS.levels(g, 0);

        // Find the deepest level that BFS reached.
        int maxLevel = 0;
        for (int l : level) {
            maxLevel = Math.max(maxLevel, l);
        }

        // Group the vertices by level and print each group.
        for (int d = 0; d <= maxLevel; d++) {
            List<Integer> frontier = new ArrayList<>();
            for (int v = 0; v < level.length; v++) {
                if (level[v] == d) {
                    frontier.add(v);
                }
            }
            System.out.println("Level " + d + ": " + frontier);
        }
    }
}
