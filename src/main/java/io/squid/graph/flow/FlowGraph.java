package io.squid.graph.flow;

import java.util.ArrayList;
import java.util.List;

/**
 * @author TopeEstLa
 */
public class FlowGraph {

    private final List<List<FlowEdge>> adjacencyList;
    private int numberOfVertices;

    public FlowGraph(int numberOfVertices) {
        this.numberOfVertices = numberOfVertices;
        this.adjacencyList = new ArrayList<>();
        for (int i = 0; i < this.numberOfVertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
        }
    }

    public List<FlowEdge> getEdges(int vertice) {
        return adjacencyList.get(vertice);
    }

    public int getNumberOfVertices() {
        return numberOfVertices;
    }
}
