package com.iceslidingpuzzle.model;

public interface Heuristic {
    public int calculateHValue(PuzzleMap map, GameState state);
}

