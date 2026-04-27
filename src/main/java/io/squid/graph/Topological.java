package io.squid.graph;

import java.util.*;

/**
 * @author TopeEstLa
 * Complexity o(E+V) E=EdgeCount V=VerticeCount
 */
public class Topological {

    public static List<Integer> runSort(Graph graph) {
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < graph.getNumberOfVertices(); i++) {
            if (!visited[i])
                dfsTopoHelper(graph, i, visited, stack);
        }

        List<Integer> result = new LinkedList<>();
        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }
        return result;
    }

    private static void dfsTopoHelper(Graph graph, int currentVertice, boolean[] visited, Stack<Integer> stack) {
        visited[currentVertice] = true;

        for (Edge edge : graph.getEdges(currentVertice)) {
            int targetVertice = edge.getTarget();
            if (!visited[targetVertice]) {
                dfsTopoHelper(graph, targetVertice, visited, stack);
            }
        }

        stack.push(currentVertice);
    }
}
