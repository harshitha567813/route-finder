import java.util.*;

class Dijkstra {

    void shortestPath(Graph g, String start, String end) {

        HashMap<String, Integer> dist = new HashMap<>();
        HashMap<String, String> parent = new HashMap<>();

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));

        for (String city : g.getGraph().keySet()) {
            dist.put(city, Integer.MAX_VALUE);
        }

        dist.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Edge edge : g.getGraph().get(current)) {
                int newDist = dist.get(current) + edge.weight;

                if (newDist < dist.get(edge.destination)) {
                    dist.put(edge.destination, newDist);
                    parent.put(edge.destination, current);
                    pq.add(edge.destination);
                }
            }
        }

        if (!dist.containsKey(end) || dist.get(end) == Integer.MAX_VALUE) {
            System.out.println("No path found.");
            return;
        }

        System.out.println("Distance: " + dist.get(end));

        List<String> path = new ArrayList<>();
        String temp = end;

        while (temp != null) {
            path.add(temp);
            temp = parent.get(temp);
        }

        Collections.reverse(path);

        System.out.println("Path: " + String.join(" -> ", path));
    }
}