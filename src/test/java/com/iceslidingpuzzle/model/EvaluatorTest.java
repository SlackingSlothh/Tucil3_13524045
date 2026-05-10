package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EvaluatorTest {
    @Test
    void evaluatorInterfaceCanBeImplemented() {
        Evaluator evaluator = new AStarEvaluator();
        SolverNode node = new SolverNode(new GameState(new Position(0, 0), 0, false), null, null, 2, 3);
        assertEquals(5, evaluator.evaluate(node));
    }
}
