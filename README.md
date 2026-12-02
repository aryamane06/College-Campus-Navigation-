# 🏫 College Campus Navigation System

A Java-based College Campus Navigation System developed using **Data Structures and Algorithms**. This project helps users find the shortest route between different locations within a college campus using Graphs and Dijkstra's Shortest Path Algorithm.

## 📌 Project Overview

Navigating through a large college campus can sometimes be confusing, especially for new students and visitors.

This project provides an interactive graphical navigation system that allows users to select a source location and a destination and find the shortest available path.

The college campus is represented as a **Weighted Graph**, where:
- Vertices represent different campus locations.
- Edges represent connections between locations.
- Edge weights represent the distance between locations.

## ✨ Features

- Graph-based representation of a college campus.
- Shortest path calculation using Dijkstra's Algorithm.
- Interactive graphical user interface using Java Swing.
- Selection of source and destination locations.
- Visual representation of the campus navigation route.
- Distance-based shortest path calculation.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical User Interface |
| Graph | Campus representation |
| Adjacency List | Graph representation |
| Dijkstra's Algorithm | Shortest path calculation |
| PriorityQueue | Efficient vertex processing |
| HashMap | Distance and path management |

## 📍 Campus Locations

The system represents the following eight campus locations:

1. Main Gate
2. Library
3. Canteen
4. Computer Department
5. Mechanical Department
6. Auditorium
7. Sports Ground
8. Parking Area

## 🧠 Data Structures and Algorithms

### 1. Graph

The campus is represented using a weighted graph.

Each location is represented as a vertex, while the connections between locations are represented as weighted edges.

An adjacency list is used to store the graph efficiently.

### 2. Dijkstra's Shortest Path Algorithm

Dijkstra's Algorithm is used to calculate the shortest path between the selected source and destination.

The algorithm:
- Initializes the distance of the source vertex to zero.
- Assigns infinity to all other vertices.
- Uses a PriorityQueue to process vertices with the smallest known distance.
- Updates distances whenever a shorter path is discovered.
- Tracks previous vertices to reconstruct the shortest route.

### 3. Time Complexity

Using an adjacency list and a PriorityQueue, the approximate time complexity is:

**O((V + E) log V)**

Where:
- V = Number of vertices.
- E = Number of edges.

## 📂 Project Structure

```text
College-Campus-Navigation/
│
├── CampusData.java
├── Dijkstra.java
├── Graph.java
├── Main.java
├── MapPanel.java
│
└── README.md
```

### Description of Java Files

| File | Description |
|---|---|
| CampusData.java | Stores campus locations and connections. |
| Graph.java | Implements the graph structure. |
| Dijkstra.java | Implements the shortest path algorithm. |
| MapPanel.java | Handles the graphical campus map and route display. |
| Main.java | Main entry point of the application. |

## ▶️ How to Run the Project

### Requirements

- Java Development Kit (JDK 21 or compatible version).
- Visual Studio Code or another Java-supported IDE.

### Steps to Execute

1. Clone or download this repository.
2. Open the project folder in Visual Studio Code.
3. Make sure Java JDK is installed and configured.
4. Open the terminal in the project directory.
5. Compile the Java files:

```bash
javac *.java
```

6. Run the application:

```bash
java Main
```

The College Campus Navigation System will launch its graphical interface.

## 🎯 Applications

- Helping students navigate college campuses.
- Assisting visitors in finding different campus locations.
- Demonstrating practical applications of Graphs.
- Understanding shortest path algorithms through a real-world problem.

## 🎓 Academic Project

**Subject:** Data Structures

**Project Title:** College Campus Navigation System

**Programming Language:** Java

**Algorithm:** Dijkstra's Shortest Path Algorithm

**Interface:** Java Swing

---

Developed as part of the Data Structures academic microproject.
