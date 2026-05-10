package com.iceslidingpuzzle.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import com.iceslidingpuzzle.model.Block;
import com.iceslidingpuzzle.model.BlockType;
import com.iceslidingpuzzle.model.Position;
import com.iceslidingpuzzle.model.PuzzleMap;
import com.iceslidingpuzzle.model.Specialization;

public class MapParser {
    private enum ParserState {
        EXPECT_DIMENSION,
        EXPECT_BLOCKS,
        EXPECT_COSTS,
        END
    }

    private final Set<String> allowedChars = Set.of("X", "O", "L", "*", "Z");
    private Map<Integer, Position> numbersRead;
    private Map<Integer, Integer> numCost;
    private String[][] mapCodes;
    private PuzzleMap result;
    private ParserState currentState;
    private int lineCount;
    private int nonBlankLineCount;
    private int row;
    private int col;
    private boolean foundStart;
    private boolean foundGoal;

    private void processLine(String line) {
        lineCount++;
        nonBlankLineCount++;
        if (line.isBlank()) {
            nonBlankLineCount--;
            return;
        }
        line = line.strip();
        String[] values;
        switch (currentState) {
            case EXPECT_DIMENSION:
                line = line.replaceAll("\\s+", " ");
                values = line.split(" ", 2);
                if (values.length != 2) {
                    throw new RuntimeException(String.format("[Line %d] Expected 2 int values, found %s", lineCount,
                            Arrays.toString(values)));
                }
                row = Integer.parseInt(values[0]);
                col = Integer.parseInt(values[1]);
                result = new PuzzleMap(row, col);
                mapCodes = new String[row][col];
                currentState = ParserState.EXPECT_BLOCKS;
                break;

            case EXPECT_BLOCKS:
                line = line.replaceAll("\\s+", "");
                values = line.split("", 0);
                if (values.length != col) {
                    throw new RuntimeException(String.format("[Line %d] Expected %d block codes, found %s", lineCount,
                            col, Arrays.toString(values)));
                }
                for (int i = 0; i < values.length; i++) {
                    if (values[i].matches("[0-9]")) {
                        int index = Integer.parseInt(values[i]);
                        if (numbersRead.containsKey(index)) {
                            throw new RuntimeException(
                                    String.format("[Line %d] Found duplicate number (%s)", lineCount, values[i]));
                        }
                        numbersRead.put(index, new Position(nonBlankLineCount - 2, i));
                    } else if (!allowedChars.contains(values[i])) {
                        throw new RuntimeException(
                                String.format("[Line %d] Found unknown char (%s)", lineCount, values[i]));
                    } else if (values[i].equals("Z")) {
                        if (foundStart) {
                            throw new RuntimeException(
                                    String.format("[Line %d] Found duplicate start position", lineCount));
                        }
                        foundStart = true;
                    } else if (values[i].equals("O")) {
                        if (foundGoal) {
                            throw new RuntimeException(
                                    String.format("[Line %d] Found duplicate goal position", lineCount));
                        }
                        foundGoal = true;
                    }
                }
                mapCodes[nonBlankLineCount - 2] = values;
                if (nonBlankLineCount - 1 == row) {
                    currentState = ParserState.EXPECT_COSTS;
                    for (int i = 0; i < numbersRead.size(); i++) {
                        if (!numbersRead.containsKey(i)) {
                            throw new RuntimeException(String.format("Missing numbered block (%d), found %s", i,
                                    numbersRead.keySet()));
                        }
                    }
                }
                break;

            case EXPECT_COSTS:
                line = line.replaceAll("\\s+", " ");
                values = line.split(" ", col);
                if (values.length != col) {
                    throw new RuntimeException(String.format("[Line %d] Expected %d int values, found %s", lineCount,
                            col, Arrays.toString(values)));
                }
                for (int i = 0; i < values.length; i++) {
                    int costRow = nonBlankLineCount - row - 2;
                    Position position = new Position(costRow, i);
                    Integer cost = Integer.parseInt(values[i]);
                    if (cost < 0) {
                        throw new RuntimeException(
                                String.format("[Line %d] Found negative cost (%d)", lineCount, cost));
                    }
                    List<Map.Entry<Integer, Position>> numPosition = numbersRead.entrySet().stream()
                            .filter(entry -> entry.getValue().equals(position)).toList();
                    if (!numPosition.isEmpty()) {
                        numCost.put(numPosition.get(0).getKey(), cost);
                        continue;
                    }
                    String code = mapCodes[position.row][position.col];
                    Block block;
                    switch (code) {
                        case "Z":
                            block = new Block(Specialization.START, cost);
                            break;
                        case "O":
                            block = new Block(Specialization.GOAL, cost);
                            break;
                        case "*":
                            block = new Block(Specialization.NONE, cost);
                            break;
                        case "L":
                            block = new Block(BlockType.LAVA);
                            break;
                        case "X":
                            block = new Block(BlockType.ROCK);
                            break;
                        default:
                            throw new IllegalStateException("Unexpected map code: " + code);
                    }
                    result.setBlock(position, block);
                }
                if ((nonBlankLineCount - 1) / 2 == row) {
                    currentState = ParserState.END;
                    numbersRead.keySet().stream().sorted().forEach(key -> {
                        result.setBlock(numbersRead.get(key), new Block(key, numCost.get(key)));
                    });
                }
                break;

            case END:
                // do nothing
            default:
                break;
        }
    }

    public PuzzleMap readMap(Path path) throws IOException {
        lineCount = 0;
        nonBlankLineCount = 0;
        numbersRead = new HashMap<>();
        numCost = new HashMap<>();
        currentState = ParserState.EXPECT_DIMENSION;
        foundGoal = false;
        foundStart = false;
        try (Stream<String> stream = Files.lines(path)) {
            stream.forEach(this::processLine);
            return result;
        }
    }
}
