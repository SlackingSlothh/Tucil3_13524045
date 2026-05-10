package com.iceslidingpuzzle.model;

import java.util.ArrayList;
import java.util.List;

public class PuzzleMap {
    private final int height;
    private final int width;
    private Block[][] grid;
    private Position start;
    private Position goal;
    private List<Position> numberedBlocks;

    public PuzzleMap(int height, int width) {
        this.height = height;
        this.width = width;
        this.grid = new Block[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = new Block(BlockType.ICE);
            }
        }
        this.start = null;
        this.goal = null;
        this.numberedBlocks = new ArrayList<>();
    }

    public int getWidth() {
        return width;
    }

    public boolean isInBound(Position position) {
        if (position == null) {
            return false;
        }
        return position.row >= 0 && position.row < height &&
                position.col >= 0 && position.col < width;
    }

    public int getNumberCount() {
        return numberedBlocks.size();
    }

    public Block getBlock(Position position) {
        if (!isInBound(position)) {
            throw new IndexOutOfBoundsException("Block out of bounds");
        }
        return grid[position.row][position.col];
    }

    public void setBlock(Position position, Block block) {
        if (position == null || block == null) {
            throw new IllegalArgumentException("Position and block cannot be null");
        }
        if (!isInBound(position)) {
            throw new IndexOutOfBoundsException("Block out of bounds");
        }
        if (block.isNumbered() && getNumberCount() == 10 && !getBlock(position).isNumbered()) {
            throw new IllegalStateException("Numbered blocks cannot exceed 10");
        }
        if (getBlock(position).isNumbered()) {
            int order = 0;
            boolean found = false;
            while (!found && order < numberedBlocks.size()) {
                if (numberedBlocks.get(order) == position) {
                    found = true;
                } else {
                    order++;
                }
            }
            if (order < numberedBlocks.size()) {
                numberedBlocks.remove(order);
                for (; order < numberedBlocks.size(); order++) {
                    Position updated = numberedBlocks.get(order);
                    grid[updated.row][updated.col] = new Block(order, getBlock(updated).getCost());
                }
            }
        } else if (getBlock(position).isStart()) {
            start = null;
        } else if (getBlock(position).isGoal()) {
            goal = null;
        }
        if (block.isStart()) {
            start = position;
        } else if (block.isGoal()) {
            goal = position;
        } else if (block.isNumbered()) {
            numberedBlocks.add(position);
        }
        grid[position.row][position.col] = block;
    }

    public boolean isMapValid() {
        return start != null && goal != null;
    }

    public Position getStartPosition() {
        if (!isMapValid()) {
            throw new IllegalStateException("Invalid map configuration");
        }
        return start;
    }

    public boolean isGoal(Position position) {
        return goal != null && goal.equals(position) && getBlock(position).isGoal();
    }

    public Position getGoal() {
        return goal;
    }

    public String toString() {
        StringBuilder mapString = new StringBuilder();
        for (Block[] blocks : grid) {
            for (Block block : blocks) {
                mapString.append(block);
            }
            mapString.append("\n");
        }
        return mapString.toString();
    }

    public int scaleEuclideanDistance(int distance) {
        int minCost = Integer.MAX_VALUE;
        for (Block[] blocks : grid) {
            for (Block block : blocks) {
                if (block.isSteppable()) {
                    minCost = block.getCost() < minCost ? block.getCost() : minCost;
                }
            }
        }
        double maxEuclidean = Math.hypot(this.width, this.height);
        return (int) (distance * minCost / maxEuclidean);
    }
}
