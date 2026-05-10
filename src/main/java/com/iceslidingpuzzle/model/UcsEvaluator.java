package com.iceslidingpuzzle.model;

public class UcsEvaluator implements Evaluator {
    public int evaluate(SolverNode node) {
        return node.getGValue();
    }
}

