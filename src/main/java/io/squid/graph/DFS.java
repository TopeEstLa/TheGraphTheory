package io.squid.graph;

import java.util.ArrayList;
import java.util.List;

/**
 * @author TopeEstLa
 * Complexity o(E+V) E=EdgeCount V=VerticeCount
 */
public class DFS {

    public static List<Integer> runAlgorithm(Graph graph, int startVertice) {
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        List<Integer> value = new ArrayList<>();
        dfsHelper(graph, startVertice, visited, value);
        return value;
    }

    private static void dfsHelper(Graph graph, int currentVertice, boolean[] visited, List<Integer> value) {
        visited[currentVertice] = true;
        value.add(currentVertice);

        for (Edge edge : graph.getEdges(currentVertice)) {
            int targetVertice = edge.getTarget();
            if (!visited[targetVertice]) {
                dfsHelper(graph, targetVertice, visited, value);
            }
        }
    }
}
