package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GbfsEvaluatorTest {
    @Test
    void evaluateUsesOnlyHValue() {
        SolverNode node = new SolverNode(new GameState(new Position(0, 0), 0, false), null, null, 5, 8);
        assertEquals(8, new GbfsEvaluator().evaluate(node));
    }
}
