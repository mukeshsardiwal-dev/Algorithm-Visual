package graphs;

/** Depth-First Search — explores as far as possible down each branch, recursively. */
public class DFS {

    public static void traverse(Graph graph, int start) {
        boolean[] visited = new boolean[graph.size()];
        visit(graph, start, visited, 0);
    }

    private static void visit(Graph graph, int current, boolean[] visited, int depth) {
        visited[current] = true;
        System.out.println("  ".repeat(depth) + "Visit " + current);

        for (int neighbor : graph.neighbors(current)) {
            if (!visited[neighbor]) {
                System.out.println("  ".repeat(depth) + "-> descend to " + neighbor);
                visit(graph, neighbor, visited, depth + 1);
            }
        }
    }
}
