package io.squid.graph.mst;

import io.squid.graph.Edge;
import io.squid.graph.Graph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @author TopeEstLa
 * O((V+E)log(V))
 */
public class Prim {

    public static class FullEdge implements Comparable<Kruskal.FullEdge> {
        int src, dest;
        double weight;
        FullEdge(int s, int d, double w) { src = s; dest = d; weight = w; }

        @Override
        public int compareTo(Kruskal.FullEdge other) {
            return Double.compare(this.weight, other.weight);
        }

        @Override
        public String toString() {
            return String.format("Edge(%d, %d, %.2f)", src, dest, weight);
        }
    }

    public static List<FullEdge> getMST(Graph graph) {
        boolean[] visited = new boolean[graph.getNumberOfVertices()];
        List<FullEdge> mstEdges = new ArrayList<>();
        PriorityQueue<FullEdge> pq = new PriorityQueue<>(Comparator.comparingDouble(edge -> edge.weight));

        for (int start = 0; start < graph.getNumberOfVertices(); start++) {
            if (visited[start]) continue;

            visited[start] = true;
            for (Edge edge : graph.getEdges(start)) {
                pq.offer(new FullEdge(start, edge.getTarget(), edge.getWeight()));
            }

            while (!pq.isEmpty()) {
                FullEdge current = pq.poll();

                if (visited[current.dest]) continue;

                visited[current.dest] = true;
                mstEdges.add(current);

                for (Edge edge : graph.getEdges(current.dest)) {
                    if (!visited[edge.getTarget()]) {
                        pq.offer(new FullEdge(current.dest, edge.getTarget(), edge.getWeight()));
                    }
                }
            }
        }

        return mstEdges;
    }

}
