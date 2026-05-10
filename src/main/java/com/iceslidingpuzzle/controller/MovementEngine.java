package com.iceslidingpuzzle.controller;

import java.util.ArrayList;
import java.util.List;

import com.iceslidingpuzzle.model.*;

public class MovementEngine {
    public MoveResult slide(
            PuzzleMap map,
            GameState state,
            Direction direction) {
        if (map == null || state == null || direction == null) {
            return null;
        }
        if (state.isGameOver(map)) {
            return null;
        }
        Position current = state.getPosition();
        int totalCost = 0;
        boolean dead = false;
        List<Position> path = new ArrayList<>();
        Position next = current.move(direction);
        int numberPassed = 0;
        while (!dead) {
            if (map.isInBound(next)) {
                Block nextBlock = map.getBlock(next);
                if (!nextBlock.isPassable()) {
                    break;
                }
                totalCost += nextBlock.getCost();
                if (!nextBlock.isSteppable()) {
                    dead = true;
                } else if (nextBlock.isNumbered()) {
                    dead = nextBlock.getOrder() > (state.getNumberPassed() + numberPassed);
                    numberPassed = dead ? numberPassed : numberPassed + 1;
                }
            } else {
                dead = true;
            }
            path.add(next);
            current = next;
            next = current.move(direction);
        }
        return new MoveResult(current, totalCost, dead, path, numberPassed);
    }
}
