
public class CampusData {

    public static Graph createCampusGraph() {

        Graph graph = new Graph();

        // Add campus locations
        graph.addLocation("Main Gate");
        graph.addLocation("Library");
        graph.addLocation("Canteen");
        graph.addLocation("Computer Department");
        graph.addLocation("Mechanical Department");
        graph.addLocation("Auditorium");
        graph.addLocation("Sports Ground");
        graph.addLocation("Parking Area");

        // Connect locations with distances (in metres)

        graph.addConnection("Main Gate", "Library", 200);

        graph.addConnection("Main Gate", "Parking Area", 120);

        graph.addConnection("Library", "Canteen", 150);

        graph.addConnection("Library", "Computer Department", 250);

        graph.addConnection("Library", "Auditorium", 350);

        graph.addConnection("Canteen", "Auditorium", 180);

        graph.addConnection("Canteen", "Parking Area", 280);

        graph.addConnection("Computer Department",
                            "Mechanical Department", 200);

        graph.addConnection("Computer Department",
                            "Auditorium", 160);

        graph.addConnection("Mechanical Department",
                            "Sports Ground", 300);

        graph.addConnection("Auditorium",
                            "Sports Ground", 220);

        return graph;
    }
}
