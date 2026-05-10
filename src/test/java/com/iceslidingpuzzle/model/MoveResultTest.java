package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class MoveResultTest {
    @Test
    void gettersReturnExpectedValues() {
        Position finalPosition = new Position(1, 2);
        MoveResult result = new MoveResult(finalPosition, 7, false, Collections.emptyList(), 1);

        assertEquals(finalPosition, result.getFinalPosition());
        assertEquals(7, result.getTotalCost());
        assertFalse(result.getDead());
        assertEquals(1, result.getNumberPassed());
        assertTrue(result.getTraversedPath().isEmpty());
    }
}
