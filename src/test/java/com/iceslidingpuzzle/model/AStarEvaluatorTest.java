package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AStarEvaluatorTest {
    @Test
    void evaluateReturnsSumOfGAndH() {
        SolverNode node = new SolverNode(new GameState(new Position(0, 0), 0, false), null, null, 3, 4);
        assertEquals(7, new AStarEvaluator().evaluate(node));
    }
}
