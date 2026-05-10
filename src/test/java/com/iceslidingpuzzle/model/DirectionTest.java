package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DirectionTest {
    @Test
    void directionsContainExpectedOffsets() {
        assertEquals(-1, Direction.UP.dy);
        assertEquals(0, Direction.UP.dx);
        assertEquals(1, Direction.DOWN.dy);
        assertEquals(0, Direction.DOWN.dx);
        assertEquals(0, Direction.LEFT.dy);
        assertEquals(-1, Direction.LEFT.dx);
        assertEquals(0, Direction.RIGHT.dy);
        assertEquals(1, Direction.RIGHT.dx);
    }
}
