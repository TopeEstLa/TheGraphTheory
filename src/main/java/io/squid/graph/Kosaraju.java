package io.squid.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * @author TopeEstLa
 * Composante fortement conexe (scc), A peut parler à B et B peut parler à A
 * Complexity o(E+V) E=EdgeCount V=VerticeCount
 */
public class Kosaraju {

    public static List<List<Integer>> getSCCs(Graph graph) {
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < graph.getNumberOfVertices(); i++) {
            if (!visited[i])
                dfsKosaraju(graph, i, visited, stack);
        }

        Graph reversedGraph = graph.revert();
        List<List<Integer>> sccs = new ArrayList<>();
        boolean[] visitedV2 = new boolean[graph.getNumberOfVertices()];
        while (!stack.isEmpty()) {
            int vertice = stack.pop();
            if (!visitedV2[vertice]) {
                List<Integer> scc = new ArrayList<>();
                dfsCollect(reversedGraph, vertice, visitedV2, scc);
                sccs.add(scc);
            }
        }

        return sccs;
    }

    public static void dfsKosaraju(Graph graph, int vertice, boolean[] visited, Stack<Integer> stack) {
        visited[vertice] = true;

        for (Edge edge : graph.getEdges(vertice)) {
            int targetVertice = edge.getTarget();
            if (!visited[targetVertice]) {
                dfsKosaraju(graph, targetVertice, visited, stack);
            }
        }

        stack.push(vertice);
    }

    public static void dfsCollect(Graph graph, int vertice, boolean[] visited, List<Integer> scc) {
        visited[vertice] = true;
        scc.add(vertice);

        for (Edge edge : graph.getEdges(vertice)) {
            int targetVertice = edge.getTarget();
            if (!visited[targetVertice]) {
                dfsCollect(graph, targetVertice, visited, scc);
            }
        }
    }


}
