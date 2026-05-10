package com.iceslidingpuzzle.model;

public class GameState {
    private Position playerPos;

    private int numberPassed;

    private boolean dead;

    public GameState(Position playerPos, int numberPassed, boolean dead) {
        this.playerPos = playerPos;
        this.numberPassed = numberPassed;
        this.dead = dead;
    }

    public Position getPosition() {
        return playerPos;
    }

    public boolean isSolved(PuzzleMap map) {
        return map.isGoal(playerPos)
                && numberPassed == map.getNumberCount()
                && !dead;
    }

    public boolean isGameOver(PuzzleMap map) {
        return dead || !map.isInBound(playerPos);
    }

    public int getNumberPassed() {
        return numberPassed;
    }

    public GameState processMovement(MoveResult move) {
        return new GameState(move.getFinalPosition(), numberPassed + move.getNumberPassed(), move.getDead());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof GameState)) {
            return false;
        }
        GameState other = (GameState) o;
        return playerPos.equals(other.playerPos)
                && numberPassed == other.numberPassed
                && dead == other.dead;
    }

    @Override
    public int hashCode() {
        int result = playerPos.hashCode();
        result = 31 * result + numberPassed;
        result = 31 * result + (dead ? 1 : 0);
        return result;
    }

    public String visualize(PuzzleMap map) {
        String mapString = map.toString();
        if (!map.isInBound(playerPos)) {
            return mapString;
        }
        Position start = map.getStartPosition();
        if (playerPos.equals(start)) {
            return mapString;
        }
        StringBuilder result = new StringBuilder(mapString);
        int playerIndex = playerPos.row * (map.getWidth() + 1) + playerPos.col;
        int startIndex = start.row * (map.getWidth() + 1) + start.col;
        result.setCharAt(startIndex, '*');
        result.setCharAt(playerIndex, 'Z');
        return result.toString();
    }
}
