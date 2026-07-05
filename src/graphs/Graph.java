package graphs;

import java.util.ArrayList;
import java.util.List;

/** Simple undirected graph backed by an adjacency list. */
public class Graph {
    private final int vertices;
    private final List<List<Integer>> adj;

    public Graph(int vertices) {
        this.vertices = vertices;
        this.adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());
    }

    public void addEdge(int a, int b) {
        adj.get(a).add(b);
        adj.get(b).add(a);
    }

    public List<Integer> neighbors(int v) {
        return adj.get(v);
    }

    public int size() {
        return vertices;
    }
}
