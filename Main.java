public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(false);

        graph.addEdge("Almaty", "Astana", 2.1);
        graph.addEdge("Almaty", "Shymkent", 7.2);
        graph.addEdge("Astana", "Kostanay", 3.5);
        graph.addEdge("Astana", "Pavlodar", 4.0);
        graph.addEdge("Shymkent", "Kyzylorda", 5.4);
        graph.addEdge("Kostanay", "Kyzylorda", 2.8);
        graph.addEdge("Pavlodar", "Kyzylorda", 6.3);

        System.out.println("BFS path from Almaty to Kyzylorda:");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");
        printPath(bfs.pathTo("Kyzylorda"));

        System.out.println();

        System.out.println("Dijkstra shortest path from Almaty to Kyzylorda:");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");
        printPath(dijkstra.pathTo("Kyzylorda"));
        System.out.println("Distance: " + dijkstra.distanceTo("Kyzylorda"));
    }

    private static <V> void printPath(Iterable<V> path) {
        if (path == null) {
            System.out.println("No path found.");
            return;
        }

        boolean first = true;
        for (V vertex : path) {
            if (!first) {
                System.out.print(" -> ");
            }
            System.out.print(vertex);
            first = false;
        }
        System.out.println();
    }
}
