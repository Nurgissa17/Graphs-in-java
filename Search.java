import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class Search<V> {
    protected WeightedGraph<V> graph;
    protected V source;
    protected HashSet<V> marked = new HashSet<>();
    protected Map<V, V> edgeTo = new HashMap<>();

    public Search(WeightedGraph<V> graph, V source) {
        this.graph = graph;
        this.source = source;
    }

    public boolean hasPathTo(V vertex) {
        return marked.contains(vertex);
    }

    public Iterable<V> pathTo(V vertex) {
        if (!hasPathTo(vertex)) {
            return null;
        }

        List<V> path = new ArrayList<>();

        for (V current = vertex; current != null && !current.equals(source); current = edgeTo.get(current)) {
            path.add(current);
        }

        path.add(source);
        Collections.reverse(path);
        return path;
    }
}
