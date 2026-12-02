
import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {

        Graph graph = CampusData.createCampusGraph();

        JFrame frame = new JFrame("College Campus Navigation");

        frame.setSize(1050, 750);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // Header
        JLabel title = new JLabel(
            "COLLEGE CAMPUS NAVIGATION",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(30, 50, 80));
        title.setOpaque(true);
        title.setPreferredSize(new Dimension(1000, 75));

        // Location dropdowns
        String[] locations = {
            "Main Gate", "Library", "Canteen",
            "Computer Department", "Mechanical Department",
            "Auditorium", "Sports Ground", "Parking Area"
        };

        JComboBox<String> sourceBox = new JComboBox<>(locations);
        JComboBox<String> destinationBox = new JComboBox<>(locations);

        JButton findButton = new JButton("Find Shortest Route");
        JButton resetButton = new JButton("Reset");

        // Control panel
        JPanel controlPanel = new JPanel();

        controlPanel.add(new JLabel("Starting Point:"));
        controlPanel.add(sourceBox);

        controlPanel.add(new JLabel("Destination:"));
        controlPanel.add(destinationBox);

        controlPanel.add(findButton);
        controlPanel.add(resetButton);

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(controlPanel, BorderLayout.SOUTH);

        // Actual campus map
        MapPanel mapPanel = new MapPanel(graph);

        // Result panel
        JPanel resultPanel = new JPanel();

        JLabel resultLabel = new JLabel(
            "Select locations to find the shortest route"
        );

        resultLabel.setFont(new Font("Arial", Font.BOLD, 15));

        resultPanel.add(resultLabel);

        // Find route button
        findButton.addActionListener(e -> {

            String source =
                (String) sourceBox.getSelectedItem();

            String destination =
                (String) destinationBox.getSelectedItem();

            Dijkstra.Result result =
                Dijkstra.findShortestPath(
                    graph, source, destination
                );

            if (result.distance == -1) {

                resultLabel.setText("No route available.");

                mapPanel.setShortestPath(
                    new java.util.ArrayList<>()
                );

            } else {

                String route = String.join(
                    " -> ", result.path
                );

                resultLabel.setText(
                    "<html>Shortest Route: " + route +
                    "<br>Total Distance: " +
                    result.distance + " metres</html>"
                );

                // Highlight route on campus map
                mapPanel.setShortestPath(result.path);
            }
        });

        // Reset button
        resetButton.addActionListener(e -> {

            sourceBox.setSelectedIndex(0);
            destinationBox.setSelectedIndex(0);

            resultLabel.setText(
                "Select locations to find the shortest route"
            );

            mapPanel.setShortestPath(
                new java.util.ArrayList<>()
            );
        });

        // Add components
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(mapPanel, BorderLayout.CENTER);
        mainPanel.add(resultPanel, BorderLayout.SOUTH);

        frame.add(mainPanel);

        frame.setVisible(true);
    }
}

