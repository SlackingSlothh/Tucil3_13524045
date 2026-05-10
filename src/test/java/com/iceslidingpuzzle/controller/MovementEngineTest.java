package com.iceslidingpuzzle.controller;

import com.iceslidingpuzzle.model.Block;
import com.iceslidingpuzzle.model.BlockType;
import com.iceslidingpuzzle.model.Direction;
import com.iceslidingpuzzle.model.GameState;
import com.iceslidingpuzzle.model.PuzzleMap;
import com.iceslidingpuzzle.model.Position;
import com.iceslidingpuzzle.model.Specialization;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovementEngineTest {
    @Test
    void slideReturnsNullForNullArguments() {
        MovementEngine engine = new MovementEngine();
        assertNull(engine.slide(null, null, null));
    }

    @Test
    void slideToGoalStopsAtGoalBeforeRock() {
        PuzzleMap map = new PuzzleMap(1, 3);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(Specialization.GOAL, 0));
        map.setBlock(new Position(0, 2), new Block(BlockType.ROCK));

        GameState state = new GameState(start, 0, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertFalse(result.getDead());
        assertEquals(new Position(0, 1), result.getFinalPosition());
        assertEquals(0, result.getTotalCost());
        assertEquals(1, result.getTraversedPath().size());
        assertEquals(new Position(0, 1), result.getTraversedPath().get(0));
    }

    @Test
    void slideToRockStopsBeforeEnteringRock() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(BlockType.ROCK));

        GameState state = new GameState(start, 0, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertFalse(result.getDead());
        assertEquals(start, result.getFinalPosition());
        assertEquals(0, result.getTotalCost());
        assertTrue(result.getTraversedPath().isEmpty());
    }

    @Test
    void slideToLavaEndsInDeath() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(BlockType.LAVA));

        GameState state = new GameState(start, 0, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertTrue(result.getDead());
        assertEquals(new Position(0, 1), result.getFinalPosition());
        assertEquals(0, result.getTotalCost());
        assertEquals(0, result.getNumberPassed());
    }

    @Test
    void slideToCorrectOrderNumberWhenCountAlreadyPassed() {
        PuzzleMap map = new PuzzleMap(1, 3);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(0, 1));
        map.setBlock(new Position(0, 2), new Block(BlockType.ROCK));

        GameState state = new GameState(start, 1, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertFalse(result.getDead());
        assertEquals(new Position(0, 1), result.getFinalPosition());
        assertEquals(1, result.getNumberPassed());
    }

    @Test
    void slideToIncorrectOrderNumberDies() {
        PuzzleMap map = new PuzzleMap(1, 3);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(new Position(0, 1), new Block(1, 1));
        map.setBlock(new Position(0, 2), new Block(Specialization.GOAL, 0));

        GameState state = new GameState(start, 0, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertTrue(result.getDead());
        assertEquals(new Position(0, 1), result.getFinalPosition());
        assertEquals(0, result.getNumberPassed());
    }

    @Test
    void slideOutOfBoundsDiesAtBoundary() {
        PuzzleMap map = new PuzzleMap(1, 1);
        Position start = new Position(0, 0);
        map.setBlock(start, new Block(Specialization.START, 0));

        GameState state = new GameState(start, 0, false);
        MovementEngine engine = new MovementEngine();
        var result = engine.slide(map, state, Direction.RIGHT);

        assertNotNull(result);
        assertTrue(result.getDead());
        assertEquals(new Position(0, 1), result.getFinalPosition());
        assertEquals(0, result.getTotalCost());
    }

}
