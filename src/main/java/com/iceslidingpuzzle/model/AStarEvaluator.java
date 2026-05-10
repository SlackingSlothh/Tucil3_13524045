package com.iceslidingpuzzle.model;

public class AStarEvaluator implements Evaluator {
    public int evaluate(SolverNode node) {
        return node.getGValue() + node.getHValue();
    }
}
