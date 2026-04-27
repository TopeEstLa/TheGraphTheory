package io.squid.graph;

/**
 * @author TopeEstLa
 */
public class Edge {

    private final int target;
    private final double weight;

    public Edge(int target, double weight) {
        this.target = target;
        this.weight = weight;
    }

    public int getTarget() {
        return target;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return String.format("-(%.1f)-> %d", weight, target);
    }
}
