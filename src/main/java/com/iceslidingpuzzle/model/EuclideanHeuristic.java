package com.iceslidingpuzzle.model;

public class EuclideanHeuristic implements Heuristic {
    public int calculateHValue(PuzzleMap map, GameState state) {
        int value = state.getPosition().euclideanDistance(map.getGoal());
        if (map.scaleEuclideanDistance(value) == 0) {
            return value;
        }
        return map.scaleEuclideanDistance(value);
    }
}
