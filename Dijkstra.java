
import java.util.*;

public class Dijkstra {

    // Stores a location along with the distance required
    // to reach that location from the source.
    static class NodeDistance {

        String location;
        int distance;

        // Constructor to initialise location and distance
        NodeDistance(String location, int distance) {
            this.location = location;
            this.distance = distance;
        }
    }

    // Stores the final shortest path and its total distance
    static class Result {

        ArrayList<String> path;
        int distance;

        // Constructor to initialise the result
        Result(ArrayList<String> path, int distance) {
            this.path = path;
            this.distance = distance;
        }
    }

    // Finds the shortest path between source and destination
    public static Result findShortestPath(
            Graph graph, String source, String destination) {

        // Stores the currently known shortest distance
        // from the source to every location.
        HashMap<String, Integer> distances = new HashMap<>();

        // Stores the previous location in the shortest path.
        // Used later to reconstruct the complete route.
        HashMap<String, String> previous = new HashMap<>();

        // PriorityQueue processes the location having
        // the SMALLEST distance first.
        PriorityQueue<NodeDistance> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a.distance, b.distance)
            );

        // STEP 1: INITIALISATION

        // Initially, we assume every location is unreachable.
        // Integer.MAX_VALUE represents infinity.
        for (String location : graph.getAdjList().keySet()) {
            distances.put(location, Integer.MAX_VALUE);
        }

        // Distance from the source to itself is always zero.
        distances.put(source, 0);

        // Insert the source location into the PriorityQueue
        // with distance 0 because it is our starting point.
        pq.add(new NodeDistance(source, 0));


        // STEP 2: PROCESS LOCATIONS

        // Continue until the PriorityQueue becomes empty.
        // This means there are no more locations to process.
        while (!pq.isEmpty()) {

            // poll() removes AND returns the element with
            // the SMALLEST priority (smallest distance).
            //
            // For example, if the queue contains:
            // Main Gate (0), Parking (120), Library (200)
            // poll() returns Main Gate (0) first.
            //
            // The returned object is stored in 'current'.
            NodeDistance current = pq.poll();

            // Extract the location name from the returned object.
            String currentLocation = current.location;


            // STEP 3: IGNORE OUTDATED ENTRIES

            // A location may enter the PriorityQueue multiple times
            // if we discover a shorter route to it later.
            //
            // If the distance stored in this queue entry is greater
            // than the latest shortest distance in our HashMap,
            // this entry is outdated and should be ignored.
            //
            // continue skips the remaining code of this iteration
            // and moves to the next PriorityQueue element.
            if (current.distance > distances.get(currentLocation)) {
                continue;
            }


            // If the destination has been removed from the queue
            // with its smallest valid distance, its shortest distance
            // is final. Therefore, we can stop the algorithm.
            if (currentLocation.equals(destination)) {
                break;
            }


            // STEP 4: EXPLORE NEIGHBOURING LOCATIONS

            // Get all locations directly connected to the
            // current location using the adjacency list.
            for (Graph.Edge edge :
                    graph.getAdjList().get(currentLocation)) {

                // Calculate the distance to the neighbour
                // by travelling through the current location.
                int newDistance =
                    current.distance + edge.distance;


                // STEP 5: RELAXATION

                // Check whether the newly calculated route
                // is shorter than the previously known route.
                if (newDistance < distances.get(edge.destination)) {

                    // Update the shortest known distance
                    // to this neighbouring location.
                    distances.put(edge.destination, newDistance);

                    // Store the current location as the predecessor
                    // of this neighbour in the shortest route.
                    previous.put(edge.destination, currentLocation);

                    // Insert the updated distance into the queue.
                    //
                    // We add a NEW entry instead of modifying an
                    // existing PriorityQueue entry.
                    // The PriorityQueue will process the smallest
                    // distance first.
                    pq.add(
                        new NodeDistance(edge.destination, newDistance)
                    );
                }
            }
        }


        // STEP 6: CHECK IF DESTINATION IS REACHABLE

        // If the distance is still infinity, no route exists
        // between the source and destination.
        if (distances.get(destination) == Integer.MAX_VALUE) {

            // Return an empty path and -1 to indicate no route.
            return new Result(new ArrayList<>(), -1);
        }


        // STEP 7: RECONSTRUCT THE SHORTEST PATH

        // Create an ArrayList to store the final route.
        ArrayList<String> path = new ArrayList<>();

        // Start reconstruction from the destination.
        String current = destination;

        // Follow the previous map backwards until we reach
        // the source. The source has no predecessor, so
        // previous.get(source) returns null.
        while (current != null) {

            // Insert the current location at index 0.
            // This builds the path in correct source-to-destination
            // order, even though we are travelling backwards.
            path.add(0, current);

            // Move to the previous location in the shortest path.
            current = previous.get(current);
        }

        // Return the completed shortest route and its total distance.
        return new Result(path, distances.get(destination));
    }
}

