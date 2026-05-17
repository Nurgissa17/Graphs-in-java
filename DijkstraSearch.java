import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<V, Double> distTo = new HashMap<>();

    public DijkstraSearch(WeightedGraph<V> graph, V source) {
        super(graph, source);
        dijkstra();
    }

    private void dijkstra() {
        for (Vertex<V> vertex : graph.getVertices()) {
            distTo.put(vertex.getData(), Double.POSITIVE_INFINITY);
        }

        distTo.put(source, 0.0);

        PriorityQueue<VertexDistance<V>> pq = new PriorityQueue<>();
        pq.add(new VertexDistance<>(source, 0.0));

        while (!pq.isEmpty()) {
            VertexDistance<V> current = pq.poll();
            V currentData = current.vertex;

            if (marked.contains(currentData)) {
                continue;
            }

            marked.add(currentData);

            for (Map.Entry<Vertex<V>, Double> entry : graph.getAdjacentVertices(currentData).entrySet()) {
                V neighborData = entry.getKey().getData();
                double weight = entry.getValue();
                double newDistance = distTo.get(currentData) + weight;

                if (newDistance < distTo.get(neighborData)) {
                    distTo.put(neighborData, newDistance);
                    edgeTo.put(neighborData, currentData);
                    pq.add(new VertexDistance<>(neighborData, newDistance));
                }
            }
        }
    }

    public double distanceTo(V vertex) {
        return distTo.getOrDefault(vertex, Double.POSITIVE_INFINITY);
    }

    private static class VertexDistance<V> implements Comparable<VertexDistance<V>> {
        private V vertex;
        private double distance;

        public VertexDistance(V vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(VertexDistance<V> other) {
            return Double.compare(this.distance, other.distance);
        }
    }
}
