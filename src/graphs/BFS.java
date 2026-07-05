package graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/** Breadth-First Search — explores a graph level by level using a queue. */
public class BFS {

    public static void traverse(Graph graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        Deque<Integer> queue = new ArrayDeque<>();

        queue.add(start);
        visited[start] = true;
        System.out.println("Enqueue " + start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visit " + current);

            for (int neighbor : graph.neighbors(current)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                    System.out.println("  Enqueue " + neighbor + " (parent " + current + ")");
                }
            }
        }
    }
}
