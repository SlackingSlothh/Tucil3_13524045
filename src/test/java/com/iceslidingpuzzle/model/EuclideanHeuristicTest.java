package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EuclideanHeuristicTest {
    @Test
    void calculateHValueUsesPositionDistance() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position goal = new Position(0, 1);
        map.setBlock(new Position(0, 0), new Block(Specialization.START, 0));
        map.setBlock(goal, new Block(Specialization.GOAL, 0));
        GameState state = new GameState(new Position(0, 0), 0, false);

        assertEquals(1, new EuclideanHeuristic().calculateHValue(map, state));
    }
}
