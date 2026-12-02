
import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MapPanel extends JPanel {

    private Graph graph;
    private java.util.List<String> shortestPath;

    private HashMap<String, Point> positions;

    public MapPanel(Graph graph) {

        this.graph = graph;
        shortestPath = new ArrayList<>();

        setBackground(new Color(240, 245, 250));

        setBorder(
            BorderFactory.createTitledBorder("Campus Map")
        );

        positions = new HashMap<>();

        // Position of each campus location
        positions.put("Main Gate", new Point(100, 180));
        positions.put("Library", new Point(280, 100));
        positions.put("Canteen", new Point(450, 100));
        positions.put("Computer Department", new Point(450, 260));
        positions.put("Mechanical Department", new Point(650, 340));
        positions.put("Auditorium", new Point(650, 150));
        positions.put("Sports Ground", new Point(830, 300));
        positions.put("Parking Area", new Point(100, 340));
    }

    // Update the shortest route
    public void setShortestPath(java.util.List<String> path) {

        shortestPath = new ArrayList<>(path);

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Draw all campus connections
        HashSet<String> drawnEdges = new HashSet<>();

        for (String source : graph.getAdjList().keySet()) {

            for (Graph.Edge edge : graph.getAdjList().get(source)) {

                String destination = edge.destination;

                String edgeKey = source.compareTo(destination) < 0
                    ? source + "-" + destination
                    : destination + "-" + source;

                if (drawnEdges.contains(edgeKey)) {
                    continue;
                }

                drawnEdges.add(edgeKey);

                Point p1 = positions.get(source);
                Point p2 = positions.get(destination);

                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(2));

                g2.drawLine(p1.x, p1.y, p2.x, p2.y);

                int midX = (p1.x + p2.x) / 2;
                int midY = (p1.y + p2.y) / 2;

                g2.setColor(Color.DARK_GRAY);

                g2.drawString(
                    edge.distance + "m",
                    midX,
                    midY - 5
                );
            }
        }

        // Highlight the shortest route
        g2.setColor(new Color(30, 160, 80));
        g2.setStroke(new BasicStroke(5));

        for (int i = 0; i < shortestPath.size() - 1; i++) {

            Point p1 = positions.get(shortestPath.get(i));
            Point p2 = positions.get(shortestPath.get(i + 1));

            g2.drawLine(p1.x, p1.y, p2.x, p2.y);
        }

        // Draw campus locations
        for (String location : positions.keySet()) {

            Point p = positions.get(location);

            g2.setColor(new Color(35, 75, 125));

            g2.fillOval(
                p.x - 12,
                p.y - 12,
                24,
                24
            );

            g2.setColor(Color.WHITE);

            g2.fillOval(
                p.x - 4,
                p.y - 4,
                8,
                8
            );

            g2.setColor(Color.BLACK);

            g2.setFont(new Font("Arial", Font.BOLD, 11));

            g2.drawString(
                location,
                p.x - 35,
                p.y + 28
            );
        }
    }
}
