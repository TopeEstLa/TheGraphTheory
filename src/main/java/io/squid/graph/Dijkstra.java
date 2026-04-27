package io.squid.graph;

import java.util.*;

/**
 * @author TopeEstLa
 * This impl with a PriorityQueue is O((V+E)log(V)
 * Other are O(V^2)
 */
public class Dijkstra {

    private static class NodeDistance {
        int node;
        double distance;

        NodeDistance(int node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    public static List<Integer> getShortestPaths(Graph graph, int source, int target) {
        double[] distances = new double[graph.getNumberOfVertices()];
        int[] parent = new int[graph.getNumberOfVertices()];


        Arrays.fill(distances, Double.POSITIVE_INFINITY);
        Arrays.fill(parent, -1);

        distances[source] = 0;

        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.distance));
        pq.offer(new NodeDistance(source, 0));

        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            int node = current.node;
            double dist = current.distance;

            if (dist > distances[node]) continue; // Skip if we already have a shorter path

            for (Edge edge : graph.getEdges(node)) {
                int v = edge.getTarget();
                double weight = edge.getWeight();

                if (distances[node] + weight < distances[v]) {
                    distances[v] = distances[node] + weight;
                    parent[v] = node;
                    pq.add(new NodeDistance(v, distances[v]));
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if (distances[target] == Double.POSITIVE_INFINITY) {
            return path;
        }
        for (int at = target; at != -1; at = parent[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }
}
