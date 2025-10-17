

import java.io.*;
import java.util.*;

public class MetroRouteFinder {

    static Graph metro = new Graph();

    public static void loadData() throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader("data/metro_data.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                metro.addStation(parts[0], parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
            }
        }
    }

    public static void main(String[] args) throws Exception {
        loadData();
        Scanner sc = new Scanner(System.in);
        System.out.println("=== HYDERABAD METRO ROUTE FINDER ===");
        System.out.println("Stations: " + metro.getStations());
        System.out.print("Enter start station: ");
        String start = sc.nextLine();
        System.out.print("Enter destination: ");
        String end = sc.nextLine();

        System.out.println("1. Shortest by Distance\n2. Shortest by Time");
        int choice = sc.nextInt();
        boolean byTime = (choice == 2);

        Dijkstra.PathResult result = Dijkstra.findShortestPath(metro, start, byTime);
        List<String> path = Dijkstra.getPath(result.previous, start, end);

        if (path.isEmpty()) {
            System.out.println("No route found!");
            return;
        }

        System.out.println("Route: " + String.join(" -> ", path));
        int total = result.distance.get(end);
        System.out.println(byTime ? "Total Time: " + total + " mins" : "Total Distance: " + total + " km");

        double fare = 10 + (total * 2.5);
        System.out.println("Estimated Fare: ₹" + fare);
    }
}
