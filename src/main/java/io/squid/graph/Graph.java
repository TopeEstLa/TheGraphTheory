package io.squid.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * @author TopeEstLa
 */
public class Graph {

    private final List<List<Edge>> adjacencyList;

    private int numberOfVertices;
    private boolean directed;

    public Graph(int numberOfVertices, boolean directed) {
        this.numberOfVertices = numberOfVertices;
        this.adjacencyList = new ArrayList<>();
        for (int i = 0; i < numberOfVertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
        this.directed = directed;
    }

    public void addEdge(int source, int target) {
        this.adjacencyList.get(source).add(new Edge(target, 1.0));
        if (!directed) {
            this.adjacencyList.get(target).add(new Edge(source, 1.0));
        }
    }

    public void addEdge(int source, int target, double weight) {
        this.adjacencyList.get(source).add(new Edge(target, weight));
        if (!directed) {
            this.adjacencyList.get(target).add(new Edge(source, weight));
        }
    }

    public List<Edge> getEdges(int vertice) {
        return adjacencyList.get(vertice);
    }

    public int degree(int vertice) {
        return adjacencyList.get(vertice).size();
    }

    public Graph revert() {
        Graph graph = new Graph(numberOfVertices, directed);
        for (int i = 0; i < numberOfVertices; i++) {
            for (Edge edge : adjacencyList.get(i)) {
                graph.addEdge(edge.getTarget(), i, edge.getWeight());
            }
        }
        return graph;
    }

    public int getNumberOfVertices() {
        return numberOfVertices;
    }

    public boolean isDirected() {
        return directed;
    }
}
