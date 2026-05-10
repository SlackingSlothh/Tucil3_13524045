package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UcsEvaluatorTest {
    @Test
    void evaluateUsesOnlyGValue() {
        SolverNode node = new SolverNode(new GameState(new Position(0, 0), 0, false), null, null, 6, 9);
        assertEquals(6, new UcsEvaluator().evaluate(node));
    }
}
