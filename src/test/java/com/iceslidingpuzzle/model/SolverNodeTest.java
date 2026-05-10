package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SolverNodeTest {
    @Test
    void nodePropertiesAreRetained() {
        GameState state = new GameState(new Position(0, 0), 0, false);
        SolverNode parent = new SolverNode(state, null, Direction.RIGHT, 1, 2);
        SolverNode child = new SolverNode(state, parent, Direction.DOWN, 3, 4);

        assertEquals(state, child.getState());
        assertSame(parent, child.getParent());
        assertEquals(Direction.DOWN, child.getDirection());
        assertFalse(child.isRoot());
        assertEquals(4, child.getHValue());
        assertEquals(3, child.getGValue());
    }
}
