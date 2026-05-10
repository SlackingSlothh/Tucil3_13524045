package com.iceslidingpuzzle.model;

public class Block {
    private BlockType type;
    private Specialization specificType;
    private int order;
    private int cost;

    public Block(BlockType type) {
        this.type = type;
        this.specificType = Specialization.NONE;
        this.order = 0;
        this.cost = 0;
    }

    public Block(Specialization specificType, int cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Cost can't be negative");
        }
        this.type = BlockType.ICE;
        this.specificType = specificType;
        this.order = 0;
        this.cost = cost;
    }

    public Block(int order, int cost) {
        if (order < 0 || order > 9) {
            throw new IllegalArgumentException("Order must be 0-9");
        }
        if (cost < 0) {
            throw new IllegalArgumentException("Cost can't be negative");
        }
        this.type = BlockType.ICE;
        this.specificType = Specialization.NUMBERED;
        this.order = order;
        this.cost = cost;
    }

    public boolean isPassable() {
        return type != BlockType.ROCK;
    }

    public boolean isSteppable() {
        return type == BlockType.ICE;
    }

    public boolean isStart() {
        if (!isSteppable()) {
            return false;
        }
        return specificType == Specialization.START;
    }

    public boolean isGoal() {
        if (!isSteppable()) {
            return false;
        }
        return specificType == Specialization.GOAL;
    }

    public boolean isNumbered() {
        if (!isSteppable()) {
            return false;
        }
        return specificType == Specialization.NUMBERED;
    }

    public int getOrder() {
        if (!isNumbered()) {
            throw new IllegalStateException("This block is not numbered");
        }
        return order;
    }

    public int getCost() {
        if (!isPassable()) {
            throw new IllegalStateException("This block is not passable");
        }
        return cost;
    }

    @Override
    public String toString() {
        if (type == BlockType.ROCK) {
            return "X";
        }
        if (type == BlockType.LAVA) {
            return "L";
        }
        switch (specificType) {
            case START:
                return "Z";
            case GOAL:
                return "O";
            case NONE:
                return "*";
            default:
                return Integer.toString(order);
        }
    }
}
