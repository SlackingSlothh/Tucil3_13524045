package com.iceslidingpuzzle.model;

import java.util.List;

public class MoveResult {
    private Position finalPosition;
    private int totalCost;
    private boolean dead;
    private List<Position> traversedPath;
    private int numberPassed = 0;

    public MoveResult(Position finalPosition, int totalCost, boolean dead, List<Position> traversedPath,
            int numberPassed) {
        this.finalPosition = finalPosition;
        this.totalCost = totalCost;
        this.dead = dead;
        this.traversedPath = traversedPath;
        this.numberPassed = numberPassed;
    }

    public Position getFinalPosition() {
        return finalPosition;
    }

    public boolean getDead() {
        return dead;
    }

    public List<Position> getTraversedPath() {
        return traversedPath;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public int getNumberPassed() {
        return numberPassed;
    }
}

