package io.squid.graph;

import java.util.*;

/**
 * @author TopeEstLa
 * Complexity o(E+V) E=EdgeCount V=VerticeCount
 * Parcours en largeur on visite toute vertices d'une ligne avant de décendre a celle d'après
 * Explore all neighbors first (Layer by layer)
 * Shortest path for unweighted graph
 * High memory usage
 */
public class BFS {

    public static List<Integer> runAlgorithm(Graph graph, int startVertice) {
        List<Integer> value = new ArrayList<>();
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertice] = true;
        queue.add(startVertice);

        while (!queue.isEmpty()) {
            int currentVertice = queue.poll();
            value.add(currentVertice);

            for (Edge edge : graph.getEdges(currentVertice)) {
                int targetVertice = edge.getTarget();
                if (!visited[targetVertice]) {
                    visited[targetVertice] = true;
                    queue.add(targetVertice);
                }
            }
        }

        return value;
    }

    /**
     * We can use BFS for a shortest path algorithm on all Directed/Undirected graph, for weighted we will need dijkstra
     * @param graph
     * @param start
     * @param end
     * @return
     */
    public static List<Integer> getShortestPath(Graph graph, int start, int end) {
        int[] parent = new int[graph.getNumberOfVertices()];
        Arrays.fill(parent, -1); // -1 means unvisited

        Queue<Integer> queue = new LinkedList<>();

        parent[start] = start;
        queue.add(start);

        boolean found = false;
        while (!queue.isEmpty()) {
            int current = queue.poll();

            if (current == end) {
                found = true;
                break;
            }

            for (Edge edge : graph.getEdges(current)) {
                if (parent[edge.getTarget()] == -1) { // If not visited
                    parent[edge.getTarget()] = current;
                    queue.add(edge.getTarget());
                }
            }
        }

        // Reconstruct the path
        List<Integer> path = new ArrayList<>();
        if (!found) return path;

        for (int v = end; v != start; v = parent[v]) {
            path.add(v);
        }
        path.add(start);
        Collections.reverse(path);

        return path;
    }

}
