package io.squid.graph.flow;

import java.util.*;

/**
 * @author TopeEstLa
 */
public class FlowBFS {

    public List<Integer> getAugmentingPath(FlowGraph graph, int source, int target) {
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        int[] parent = new int[graph.getNumberOfVertices()];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = -1;
        }

        visited[source] = true;
        Queue<Integer> queue = new LinkedList<>();
        queue.add(source);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            for (FlowEdge edge : graph.getEdges(current)) {
                if (!visited[edge.getTarget()] && edge.getResidualCapacity() > 0) {
                    visited[edge.getTarget()] = true;
                    parent[edge.getTarget()] = current;
                    queue.add(edge.getTarget());
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if (!visited[target]) {
            return path; // No augmenting path found
        }

        for (int at = target; at != -1; at = parent[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }

}
