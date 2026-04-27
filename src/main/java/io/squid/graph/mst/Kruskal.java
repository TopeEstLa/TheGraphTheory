package io.squid.graph.mst;

import io.squid.graph.Edge;
import io.squid.graph.Graph;
import io.squid.graph.UnionSort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author TopeEstLa
 * O(E log(E)) E=Edge
 */
public class Kruskal {

    public static class FullEdge implements Comparable<FullEdge> {
        int src, dest;
        double weight;
        FullEdge(int s, int d, double w) { src = s; dest = d; weight = w; }

        @Override
        public int compareTo(FullEdge other) {
            return Double.compare(this.weight, other.weight);
        }

        @Override
        public String toString() {
            return String.format("Edge(%d, %d, %.2f)", src, dest, weight);
        }
    }

    public static List<FullEdge> getMST(Graph graph) {
        List<FullEdge> allEdge = new ArrayList<>();

        for (int i = 0; i < graph.getNumberOfVertices(); i++) {
            for (Edge edge : graph.getEdges(i)) {
                if (graph.isDirected() || i < edge.getTarget()) {
                    allEdge.add(new FullEdge(i, edge.getTarget(), edge.getWeight()));
                }
            }
        }

        Collections.sort(allEdge);

        UnionSort unionSort = new UnionSort(graph.getNumberOfVertices());
        List<FullEdge> mstEdges = new ArrayList<>();

        for (FullEdge edge : allEdge) {
            if (unionSort.find(edge.src) != unionSort.find(edge.dest)) {
                unionSort.union(edge.src, edge.dest);
                mstEdges.add(edge);
            }

            if (mstEdges.size() == graph.getNumberOfVertices() - 1) break;
         }

        return mstEdges;
    }


}
