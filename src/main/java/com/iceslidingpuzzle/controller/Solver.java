package com.iceslidingpuzzle.controller;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

import com.iceslidingpuzzle.model.AStarEvaluator;
import com.iceslidingpuzzle.model.Direction;
import com.iceslidingpuzzle.model.Evaluator;
import com.iceslidingpuzzle.model.EuclideanHeuristic;
import com.iceslidingpuzzle.model.GameState;
import com.iceslidingpuzzle.model.GbfsEvaluator;
import com.iceslidingpuzzle.model.Heuristic;
import com.iceslidingpuzzle.model.MoveResult;
import com.iceslidingpuzzle.model.PuzzleMap;
import com.iceslidingpuzzle.model.SolverNode;
import com.iceslidingpuzzle.model.UcsEvaluator;

public class Solver {
    private PuzzleMap map;
    private LinkedList<SolverNode> solution;
    private Heuristic heuristic;
    private Evaluator evaluator;
    private MovementEngine mover;
    private long iterationCount;
    private double elapsed;
    private final Direction[] directions = {
            Direction.UP,
            Direction.RIGHT,
            Direction.DOWN,
            Direction.LEFT
    };
    public static final Evaluator A_STAR = new AStarEvaluator();
    public static final Evaluator UCS = new UcsEvaluator();
    public static final Evaluator GBFS = new GbfsEvaluator();
    public static final Heuristic EUCLIDEAN = new EuclideanHeuristic();

    public Solver(PuzzleMap map, Heuristic heuristic, Evaluator evaluator) {
        if (!map.isMapValid()) {
            throw new IllegalArgumentException("Invalid map configuration");
        }
        if (evaluator == null) {
            throw new IllegalArgumentException("Evaluator cannot be null");
        }
        this.map = map;
        this.solution = null;
        this.heuristic = heuristic;
        this.evaluator = evaluator;
        this.iterationCount = 0;
        this.elapsed = 0.0;
        this.mover = new MovementEngine();
    }

    public void setHeuristic(Heuristic heuristic) {
        if (heuristic == this.heuristic) {
            return;
        }
        this.heuristic = heuristic;
        this.solution = null;
        this.iterationCount = 0;
        this.elapsed = 0;
    }

    public void setEvaluator(Evaluator evaluator) {
        if (evaluator == null) {
            return;
        }
        if (evaluator == this.evaluator) {
            return;
        }
        this.evaluator = evaluator;
        this.solution = null;
        this.iterationCount = 0;
        this.elapsed = 0;
    }

    public List<SolverNode> solve() {
        if (solution != null) {
            return solution;
        }
        long startTime = System.nanoTime();
        solution = new LinkedList<>();
        GameState initialState = new GameState(map.getStartPosition(), 0, false);
        int startCost = map.getBlock(map.getStartPosition()).getCost();
        SolverNode root = new SolverNode(initialState, null, null, startCost, 0);
        PriorityQueue<SolverNode> queue = new PriorityQueue<>(Comparator.comparingInt(evaluator::evaluate));
        HashMap<GameState, Integer> bestCost = new HashMap<>();
        bestCost.put(initialState, startCost);
        queue.add(root);
        SolverNode current;
        while (!queue.isEmpty()) {
            iterationCount++;
            current = queue.poll();
            for (Direction direction : directions) {
                MoveResult moveResult = mover.slide(map, current.getState(), direction);
                if (moveResult == null || moveResult.getDead()) {
                    continue;
                }
                GameState gameState = current.getState().processMovement(moveResult);
                Integer currentCost = moveResult.getTotalCost() + current.getGValue();
                Integer bestKnownCost = bestCost.get(gameState);
                SolverNode child = new SolverNode(gameState, current, direction, currentCost.intValue(),
                        heuristic == null ? 0 : heuristic.calculateHValue(map, gameState));
                if (gameState.isSolved(map)) {
                    while (child != null) {
                        solution.addFirst(child);
                        child = child.getParent();
                    }
                    long solveTime = System.nanoTime();
                    elapsed = (solveTime - startTime) / 1000000.0;
                    return solution;
                }
                if (bestKnownCost != null) {
                    if (currentCost < bestKnownCost) {
                        bestCost.put(gameState, currentCost);
                        queue.add(child);
                    }
                } else {
                    bestCost.put(gameState, currentCost);
                    queue.add(child);
                }
            }
        }
        long endTime = System.nanoTime();
        elapsed = (endTime - startTime) / 1000000.0;
        return solution;
    }

    public double getElapsedTime() {
        return elapsed;
    }

    public long getIterationCount() {
        return iterationCount;
    }

    public String getSolutionSequence() {
        if (solution == null) {
            return null;
        }
        if (solution.isEmpty()) {
            return "No solution";
        }
        StringBuilder sequence = new StringBuilder();
        for (int i = 1; i < solution.size(); i++) {
            sequence.append(solution.get(i).getDirection().toChar());
        }
        return sequence.toString();
    }
}
