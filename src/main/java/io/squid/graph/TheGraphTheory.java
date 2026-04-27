package io.squid.graph;

import io.squid.graph.flow.FlowGraph;
import io.squid.graph.flow.MaxFlow;
import io.squid.graph.mst.Kruskal;
import io.squid.graph.mst.Prim;

import java.util.List;

/**
 * @author TopeEstLa
 */
public class TheGraphTheory {

    public static void main(String[] args) {
        Graph graph = new Graph(5, false);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        List<Integer> bfsVal = BFS.runAlgorithm(graph, 0);
        System.out.println("BFS Traversal: " + bfsVal);

        List<Integer> dfsVal = DFS.runAlgorithm(graph, 0);
        System.out.println("DFS Traversal: " + dfsVal);

        List<Integer> shortestPathFrom0To4 = BFS.getShortestPath(graph, 0, 4);
        System.out.println("Shortest path from 0 to 4: " + shortestPathFrom0To4);

        Graph directedG = new Graph(11, true);

        //A, B, C, D, E, F, G, H, I, J, K
        //0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        List<Integer> shouldBe = List.of(0, 3, 7, 2, 6, 1, 4, 5, 9, 10, 8);

        directedG.addEdge(0, 1); //A to B
        directedG.addEdge(0, 2); //A to C
        directedG.addEdge(0, 3); //A to D

        directedG.addEdge(1, 4); //B to E
        directedG.addEdge(1, 5); //B to F


        directedG.addEdge(5, 8); //F to I
        directedG.addEdge(5, 9); //F to J
        directedG.addEdge(9, 10);//J to K

        directedG.addEdge(2, 6); //C to G
        directedG.addEdge(6, 10);//G to K

        directedG.addEdge(3, 7); //D to H

        List<Integer> sort = Topological.runSort(directedG);
        System.out.println("TopologicalSort " + sort);

        Graph composeConnexe = new Graph(8, true);

        composeConnexe.addEdge(0, 1);
        composeConnexe.addEdge(1, 2);
        composeConnexe.addEdge(2, 3);
        composeConnexe.addEdge(3, 0);

        composeConnexe.addEdge(4, 5);
        composeConnexe.addEdge(5, 6);
        composeConnexe.addEdge(6, 7);
        composeConnexe.addEdge(7, 4);

        composeConnexe.addEdge(3, 4);

        List<List<Integer>> sccs = Kosaraju.getSCCs(composeConnexe);
        System.out.println("SCCs: " + sccs);

        Graph kruskaGraph = new Graph(6, false);

        kruskaGraph.addEdge(0, 1, 4);
        kruskaGraph.addEdge(0, 2, 3);
        kruskaGraph.addEdge(1, 2, 1);
        kruskaGraph.addEdge(1, 3, 2);

        List<Kruskal.FullEdge> mst = Kruskal.getMST(kruskaGraph);
        System.out.println("MST: " + mst);

        List<Prim.FullEdge> mstP = Prim.getMST(kruskaGraph);
        System.out.println("MST Prim: " + mstP);

        Graph dijkstraGraph = new Graph(6, true);

        dijkstraGraph.addEdge(0, 1, 4);
        dijkstraGraph.addEdge(0, 2, 3);
        dijkstraGraph.addEdge(1, 2, 1);
        dijkstraGraph.addEdge(1, 3, 2);
        dijkstraGraph.addEdge(2, 3, 4);
        dijkstraGraph.addEdge(3, 4, 2);
        dijkstraGraph.addEdge(4, 5, 6);

        List<Integer> shortestPath = Dijkstra.getShortestPaths(dijkstraGraph, 0, 5);
        System.out.println("Shortest path from 0 to 5: " + shortestPath);

        FlowGraph flowGraph = new FlowGraph(4);
        flowGraph.addEdge(0, 1, 3);
        flowGraph.addEdge(0, 2, 2);

        flowGraph.addEdge(1, 2, 1);

        flowGraph.addEdge(1, 3, 2);
        flowGraph.addEdge(2, 3, 4);

        double maxFlow = MaxFlow.calculateMaxFlow(flowGraph, 0, 3);

        System.out.println("Max flow from 0 to 3: " + maxFlow);
    }

}
