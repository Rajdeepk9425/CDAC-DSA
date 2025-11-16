package in.blr.cdac.pgdac.July11;

import java.util.*;

class Graph {
    private Map<Vertex, List<Vertex>> adjacentVertices;

    class Vertex {
        String label;

        Vertex(String label) {
            this.label = label;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Vertex vertex = (Vertex) obj;
            return Objects.equals(label, vertex.label);
        }

        @Override
        public int hashCode() {
            return Objects.hash(label);
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public Graph() {
        this.adjacentVertices = new HashMap<>();
    }

    public void addVertex(String label) {
        adjacentVertices.putIfAbsent(new Vertex(label), new ArrayList<>());
    }

    public void addEdge(String label1, String label2) {
        Vertex v1 = new Vertex(label1);
        Vertex v2 = new Vertex(label2);
        List<Vertex> list = adjacentVertices.get(v1);
        if (list != null) {
            list.add(v2);
        } else {
            System.err.println("⚠️ Warning: Vertex " + label1 + " not found!");
        }
    }

    public List<Vertex> getAdjVertices(String label) {
        List<Vertex> list = adjacentVertices.get(new Vertex(label));
        if (list == null)
            return new ArrayList<>(); // prevent NullPointerException
        return list;
    }

    public String printGraph() {
        StringBuilder sb = new StringBuilder();
        for (Vertex v : adjacentVertices.keySet()) {
            sb.append(v.label).append(" -> ");
            List<Vertex> adj = adjacentVertices.get(v);
            for (Vertex a : adj) {
                sb.append(a.label).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}


class GraphTraversal {

    static Set<String> depthFirstTraversal(Graph graph, String startAt) {
        Set<String> visited = new LinkedHashSet<>();
        Stack<String> stack = new Stack<>();
        stack.push(startAt);

        while (!stack.isEmpty()) {
            String vertex = stack.pop();
            if (!visited.contains(vertex)) {
                visited.add(vertex);
                for (Graph.Vertex v : graph.getAdjVertices(vertex)) {
                    stack.push(v.label);
                }
            }
        }
        return visited;
    }

    static Set<String> breadthFirstTraversal(Graph graph, String startAt) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(startAt);
        visited.add(startAt);

        while (!queue.isEmpty()) {
            String vertex = queue.poll();
            for (Graph.Vertex v : graph.getAdjVertices(vertex)) {
                if (!visited.contains(v.label)) {
                    visited.add(v.label);
                    queue.add(v.label);
                }
            }
        }
        return visited;
    }
}


public class GraphDS {

    public static void main(String[] args) {
        new GraphDS().createGraph();
    }

    Graph createGraph() {
        Graph graph = new Graph();

        graph.addVertex("Chennai");
        graph.addVertex("Bangalore");
        graph.addVertex("Tokyo");
        graph.addVertex("London");
        graph.addVertex("Hongkong");
        graph.addVertex("NewYork");

        graph.addEdge("Chennai", "Bangalore");
        graph.addEdge("Chennai", "Tokyo");
        graph.addEdge("Chennai", "London");
        graph.addEdge("Chennai", "NewYork");
        graph.addEdge("Bangalore", "Hongkong");
        graph.addEdge("Bangalore", "NewYork");
        graph.addEdge("Hongkong", "NewYork");
        graph.addEdge("NewYork", "London");
        graph.addEdge("London", "Tokyo");

        System.out.println("The Graph:");
        System.out.println(graph.printGraph());

        System.out.println("DFS Traversal from Chennai: " +
                GraphTraversal.depthFirstTraversal(graph, "Chennai"));

        System.out.println("BFS Traversal from Chennai: " +
                GraphTraversal.breadthFirstTraversal(graph, "Chennai"));

        return graph;
    }
}
