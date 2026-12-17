package com.example.staticanalysisdetector;

public abstract class GraphNode {
    public abstract void accept(Visitor visitor);
}

interface Visitor {
    void visit(BasicBlock block);
}