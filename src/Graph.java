import java.util.*;

class Graph {

    HashMap<String, List<Edge>> graph = new HashMap<>();

    void addCity(String city) {
        graph.putIfAbsent(city, new ArrayList<>());
    }

    void addRoute(String source, String destination, int distance) {

        graph.putIfAbsent(source, new ArrayList<>());
        graph.putIfAbsent(destination, new ArrayList<>());

        graph.get(source).add(new Edge(destination, distance));
        graph.get(destination).add(new Edge(source, distance));
    }

    void showGraph() {
        for (String city : graph.keySet()) {
            System.out.print(city + " -> ");
            for (Edge e : graph.get(city)) {
                System.out.print("(" + e.destination + "," + e.weight + ") ");
            }
            System.out.println();
        }
    }

    HashMap<String, List<Edge>> getGraph() {
        return graph;
    }
}