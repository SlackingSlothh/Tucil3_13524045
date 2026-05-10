package com.iceslidingpuzzle.model;

public class Position {
    public final int row;
    public final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public Position move(Direction direction) {
        return new Position(row + direction.dy, col + direction.dx);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Position)) {
            return false;
        }
        Position other = (Position) o;
        return (this.col == other.col && this.row == other.row);
    }

    @Override
    public int hashCode() {
        if (row >= col) {
            return row * row + row + col;
        }
        return col * col + row;
    }

    public int euclideanDistance(Position other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot calculate distance with null position");
        }
        return (int) Math.ceil(Math.hypot(this.col - other.col, this.row - other.row));
    }
}
