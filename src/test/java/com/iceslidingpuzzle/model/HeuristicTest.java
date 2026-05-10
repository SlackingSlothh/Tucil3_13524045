package com.iceslidingpuzzle.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeuristicTest {
    @Test
    void heuristicInterfaceCanBeImplemented() {
        Heuristic heuristic = new EuclideanHeuristic();
        PuzzleMap map = new PuzzleMap(1, 2);
        Position goal = new Position(0, 1);
        map.setBlock(new Position(0, 0), new Block(Specialization.START, 0));
        map.setBlock(goal, new Block(Specialization.GOAL, 0));
        GameState state = new GameState(new Position(0, 0), 0, false);

        assertEquals(1, heuristic.calculateHValue(map, state));
    }
}
