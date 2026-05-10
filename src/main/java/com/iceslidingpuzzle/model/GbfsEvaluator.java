package com.iceslidingpuzzle.model;

public class GbfsEvaluator implements Evaluator {
    public int evaluate(SolverNode node) {
        return node.getHValue();
    }
}

