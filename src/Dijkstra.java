
import java.util.*;

public class Dijkstra {

    public static class PathResult {
        Map<String, Integer> distance;
        Map<String, String> previous;
    }

    public static PathResult findShortestPath(Graph graph, String start, boolean byTime) {
        Map<String, Integer> distance = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distance::get));

        for (String s : graph.getStations()) {
            distance.put(s, Integer.MAX_VALUE);
        }
        distance.put(start, 0);
        pq.add(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();

            for (Graph.Edge edge : graph.getConnections(current)) {
                int weight = byTime ? edge.time : edge.distance;
                int newDist = distance.get(current) + weight;

                if (newDist < distance.get(edge.dest)) {
                    distance.put(edge.dest, newDist);
                    previous.put(edge.dest, current);
                    pq.add(edge.dest);
                }
            }
        }

        PathResult result = new PathResult();
        result.distance = distance;
        result.previous = previous;
        return result;
    }

    public static List<String> getPath(Map<String, String> previous, String start, String end) {
        List<String> path = new ArrayList<>();
        for (String at = end; at != null; at = previous.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        if (!path.get(0).equals(start)) return new ArrayList<>();
        return path;
    }
}

