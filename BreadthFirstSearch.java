import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<V> extends Search<V> {
    public BreadthFirstSearch(WeightedGraph<V> graph, V source) {
        super(graph, source);
        bfs();
    }

    private void bfs() {
        Queue<V> queue = new LinkedList<>();

        marked.add(source);
        queue.add(source);

        while (!queue.isEmpty()) {
            V current = queue.poll();

            for (Vertex<V> neighbor : graph.getAdjacentVertices(current).keySet()) {
                V neighborData = neighbor.getData();

                if (!marked.contains(neighborData)) {
                    marked.add(neighborData);
                    edgeTo.put(neighborData, current);
                    queue.add(neighborData);
                }
            }
        }
    }
}
