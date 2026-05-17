import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<V, Vertex<V>> vertices = new HashMap<>();
    private boolean directed;

    public WeightedGraph() {
        this(false);
    }

    public WeightedGraph(boolean directed) {
        this.directed = directed;
    }

    public void addVertex(V data) {
        vertices.putIfAbsent(data, new Vertex<>(data));
    }

    public void addEdge(V sourceData, V destData, double weight) {
        addVertex(sourceData);
        addVertex(destData);

        Vertex<V> source = vertices.get(sourceData);
        Vertex<V> dest = vertices.get(destData);

        source.addAdjacentVertex(dest, weight);

        if (!directed) {
            dest.addAdjacentVertex(source, weight);
        }
    }

    public boolean hasVertex(V data) {
        return vertices.containsKey(data);
    }

    public Vertex<V> getVertex(V data) {
        return vertices.get(data);
    }

    public Collection<Vertex<V>> getVertices() {
        return vertices.values();
    }

    public Map<Vertex<V>, Double> getAdjacentVertices(V data) {
        Vertex<V> vertex = vertices.get(data);
        if (vertex == null) {
            return new HashMap<>();
        }
        return vertex.getAdjacentVertices();
    }

    public double getWeight(V sourceData, V destData) {
        Vertex<V> source = vertices.get(sourceData);
        Vertex<V> dest = vertices.get(destData);

        if (source == null || dest == null) {
            return Double.POSITIVE_INFINITY;
        }

        return source.getAdjacentVertices().getOrDefault(dest, Double.POSITIVE_INFINITY);
    }
}
