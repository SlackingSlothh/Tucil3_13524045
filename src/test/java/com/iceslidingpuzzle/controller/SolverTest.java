package com.iceslidingpuzzle.controller;

import com.iceslidingpuzzle.model.Block;
import com.iceslidingpuzzle.model.EuclideanHeuristic;
import com.iceslidingpuzzle.model.Position;
import com.iceslidingpuzzle.model.PuzzleMap;
import com.iceslidingpuzzle.model.Specialization;
import com.iceslidingpuzzle.model.SolverNode;
import com.iceslidingpuzzle.model.UcsEvaluator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SolverTest {
    @Test
    void solverConstructsAndSolvesWithoutException() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position start = new Position(0, 0);
        Position goal = new Position(0, 1);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(goal, new Block(Specialization.GOAL, 0));

        Solver solver = new Solver(map, new EuclideanHeuristic(), new UcsEvaluator());
        List<SolverNode> solution = assertDoesNotThrow(solver::solve);

        assertNotNull(solution);
    }

    @Test
    void solverAllowsEvaluatorAndHeuristicUpdates() {
        PuzzleMap map = new PuzzleMap(1, 2);
        Position start = new Position(0, 0);
        Position goal = new Position(0, 1);
        map.setBlock(start, new Block(Specialization.START, 0));
        map.setBlock(goal, new Block(Specialization.GOAL, 0));

        Solver solver = new Solver(map, new EuclideanHeuristic(), new UcsEvaluator());
        solver.setHeuristic(new EuclideanHeuristic());
        solver.setEvaluator(new UcsEvaluator());

        assertNotNull(solver);
    }
}
