
import java.util.*;

public class Graph {

    // Stores locations and their connections
    private HashMap<String, ArrayList<Edge>> adjList;

    // Represents a connection between two locations
    static class Edge {

        String destination;
        int distance;

        Edge(String destination, int distance) {
            this.destination = destination;
            this.distance = distance;
        }
    }

    // Constructor
    public Graph() {
        adjList = new HashMap<>();
    }

    // Add a new location
    public void addLocation(String location) {
        adjList.putIfAbsent(location, new ArrayList<>());
    }

    // Connect two locations
    public void addConnection(String source, String destination, int distance) {

        adjList.get(source).add(new Edge(destination, distance));

        adjList.get(destination).add(new Edge(source, distance));
    }

    // Get all connections of a location
    public HashMap<String, ArrayList<Edge>> getAdjList() {
        return adjList;
    }
}
