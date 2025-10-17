

import java.util.*;

public class Graph {
    Map<String, List<Edge>> adjList = new HashMap<>();

    static class Edge {
        String dest;
        int distance;
        int time;

        Edge(String dest, int distance, int time) {
            this.dest = dest;
            this.distance = distance;
            this.time = time;
        }
    }

    public void addStation(String src, String dest, int distance, int time) {
        adjList.putIfAbsent(src, new ArrayList<>());
        adjList.putIfAbsent(dest, new ArrayList<>());

        adjList.get(src).add(new Edge(dest, distance, time));
        adjList.get(dest).add(new Edge(src, distance, time)); // undirected
    }

    public Set<String> getStations() {
        return adjList.keySet();
    }

    public List<Edge> getConnections(String station) {
        return adjList.getOrDefault(station, new ArrayList<>());
    }
}
