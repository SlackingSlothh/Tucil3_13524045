package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PuzzleMapTest {
    @Test
    void startAndGoalPositionsAreTracked() {
        PuzzleMap map = new PuzzleMap(2, 2);
        Position start = new Position(0, 0);
        Position goal = new Position(1, 1);
        map.setBlock(start, new Block(Specialization.START, 1));
        map.setBlock(goal, new Block(Specialization.GOAL, 2));

        assertTrue(map.isMapValid());
        assertEquals(start, map.getStartPosition());
        assertEquals(goal, map.getGoal());
        assertTrue(map.isInBound(new Position(1, 1)));
        assertFalse(map.isInBound(new Position(2, 2)));
    }

    @Test
    void invalidStartPositionThrowsWhenMapIsIncomplete() {
        PuzzleMap map = new PuzzleMap(1, 1);
        assertThrows(IllegalStateException.class, map::getStartPosition);
    }
}
