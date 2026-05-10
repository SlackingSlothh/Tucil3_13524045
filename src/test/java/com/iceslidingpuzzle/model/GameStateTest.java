package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {
    @Test
    void solvedAndGameOverBehaviors() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position start = new Position(0, 0);
        Position goal = new Position(0, 1);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(goal, new Block(Specialization.GOAL, 0));
        GameState state = new GameState(goal, 0, false);

        assertTrue(state.isSolved(map));
        assertFalse(state.isGameOver(map));
    }

    @Test
    void processMovementUpdatesNumberPassed() {
        GameState state = new GameState(new Position(0, 0), 0, false);
        MoveResult move = new MoveResult(new Position(0, 1), 2, false, null, 1);
        PuzzleMap map = new PuzzleMap(1, 2);
        map.setBlock(new Position(0, 0), new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(Specialization.GOAL, 0));

        GameState next = state.processMovement(move);
        assertEquals(new Position(0, 1), next.getPosition());
        assertEquals(1, next.getNumberPassed());
        assertFalse(next.isGameOver(map));
    }

    @Test
    void equalsAndHashCodeUsePositionNumberPassedAndDead() {
        GameState first = new GameState(new Position(1, 2), 3, false);
        GameState same = new GameState(new Position(1, 2), 3, false);
        GameState differentPosition = new GameState(new Position(2, 1), 3, false);
        GameState differentNumberPassed = new GameState(new Position(1, 2), 4, false);
        GameState differentDead = new GameState(new Position(1, 2), 3, true);

        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, differentPosition);
        assertNotEquals(first, differentNumberPassed);
        assertNotEquals(first, differentDead);
    }
}
