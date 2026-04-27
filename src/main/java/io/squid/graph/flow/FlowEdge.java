package io.squid.graph.flow;

/**
 * @author TopeEstLa
 */
public class FlowEdge {
    private final int source;
    private final int target;
    private final double capacity;
    private double flow;

    public FlowEdge(int source, int target, double capacity) {
        this.source = source;
        this.target = target;
        this.capacity = capacity;
        this.flow = 0.0;
    }

    public int getSource() {
        return source;
    }

    public int getTarget() {
        return target;
    }

    public double getCapacity() {
        return capacity;
    }

    public double getFlow() {
        return flow;
    }

    public void addFlow(double additionalFlow) {
        if (flow + additionalFlow > capacity) {
            throw new IllegalArgumentException("Flow exceeds capacity");
        }
        flow += additionalFlow;
    }

     public double getResidualCapacity() {
        return capacity - flow;
    }
}
