package io.squid.graph.flow;

import java.util.List;

/**
 * @author TopeEstLa
 * Ford and Fulkerson
 */
public class MaxFlow {


        public double calculateMaxFlow(FlowGraph graph, int source, int target) {
            double maxFlow = 0.0;
            FlowBFS bfs = new FlowBFS();

            while (true) {
                List<Integer> path = bfs.getAugmentingPath(graph, source, target);
                if (path.isEmpty()) {
                    break;
                }

                // Find the minimum residual capacity along the path
                double pathFlow = Double.MAX_VALUE;
                for (int i = 0; i < path.size() - 1; i++) {
                    int u = path.get(i);
                    int v = path.get(i + 1);
                    for (FlowEdge edge : graph.getEdges(u)) {
                        if (edge.getTarget() == v) {
                            pathFlow = Math.min(pathFlow, edge.getResidualCapacity());
                        }
                    }
                }

                // Update the flow along the path
                for (int i = 0; i < path.size() - 1; i++) {
                    int u = path.get(i);
                    int v = path.get(i + 1);
                    for (FlowEdge edge : graph.getEdges(u)) {
                        if (edge.getTarget() == v) {
                            edge.addFlow(pathFlow);
                        }
                    }
                }

                maxFlow += pathFlow;
            }

            return maxFlow;
        }

}
