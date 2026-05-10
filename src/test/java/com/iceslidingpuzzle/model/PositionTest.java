package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {
    @Test
    void moveAppliesDirectionCorrectly() {
        Position start = new Position(1, 1);
        Position moved = start.move(Direction.UP);
        assertEquals(new Position(0, 1), moved);
    }

    @Test
    void equalsAndHashCodeWorkForSameCoordinates() {
        Position first = new Position(2, 3);
        Position second = new Position(2, 3);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void euclideanDistanceReturnsCeilingDistance() {
        Position a = new Position(0, 0);
        Position b = new Position(3, 4);
        assertEquals(5, a.euclideanDistance(b));
    }

    @Test
    void euclideanDistanceThrowsWhenOtherIsNull() {
        Position pos = new Position(0, 0);
        assertThrows(IllegalArgumentException.class, () -> pos.euclideanDistance(null));
    }
}
