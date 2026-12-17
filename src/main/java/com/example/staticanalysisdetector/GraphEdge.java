package com.example.staticanalysisdetector;

public class GraphEdge {
    private GraphNode source;
    private GraphNode destination;

    public GraphEdge(GraphNode source, GraphNode destination) {
        this.source = source;
        this.destination = destination;
    }

    public GraphNode getSource() {
        return source;
    }

    public GraphNode getDestination() {
        return destination;
    }
}