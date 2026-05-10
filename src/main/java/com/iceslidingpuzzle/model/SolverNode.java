package com.iceslidingpuzzle.model;

public class SolverNode {
    private GameState state;
    private SolverNode parent;
    private Direction direction;
    private int hValue;
    private int gValue;

    public SolverNode(GameState state, SolverNode parent, Direction direction, int gValue, int hValue) {
        this.state = state;
        this.parent = parent;
        this.direction = direction;
        this.gValue = gValue;
        this.hValue = hValue;
    }

    public GameState getState() {
        return state;
    }

    public SolverNode getParent() {
        return parent;
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isRoot() {
        return parent == null;
    }

    public int getHValue() {
        return hValue;
    }

    public int getGValue() {
        return gValue;
    }

}
