package com.iceslidingpuzzle;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.iceslidingpuzzle.controller.MapParser;
import com.iceslidingpuzzle.controller.Solver;
import com.iceslidingpuzzle.model.Evaluator;
import com.iceslidingpuzzle.model.Heuristic;
import com.iceslidingpuzzle.model.PuzzleMap;
import com.iceslidingpuzzle.model.SolverNode;

public class Main {
    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput(System.in);
        boolean repeat = true;
        while (repeat) {
            try {
                runSession(input);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            System.out.println(">> Apakah Anda ingin menjalankan program lagi? (Ya/Tidak) :");
            System.out.print("   ");
            try {
                repeat = isYes(input.readRequiredLine());
            } catch (IOException e) {
                System.out.println(e.getMessage());
                repeat = false;
            }
        }
    }

    private static void runSession(ConsoleInput input) throws IOException {
        System.out.println(">> Masukkan file input :");
        System.out.print("   ");
        String inputPath = input.readRequiredLine();
        MapParser parser = new MapParser();
        PuzzleMap map = parser.readMap(Paths.get(inputPath));

        System.out.println(">> Algoritma apa yang anda pilih? (UCS/GBFS/A*)");
        System.out.print("   ");
        Evaluator evaluator = chooseEvaluator(input.readRequiredLine());

        Heuristic heuristic = null;
        if (evaluator == Solver.A_STAR || evaluator == Solver.GBFS) {
            System.out.println(">> Heuristic apa yang anda pilih? (H1/H2/H3)");
            System.out.print("   ");
            heuristic = chooseHeuristic(input.readRequiredLine());
        }

        Solver solver = new Solver(map, heuristic, evaluator);
        List<SolverNode> steps = solver.solve();
        List<String> solutionLines = buildSolutionOutput(map, solver, steps);
        printLines(solutionLines);

        System.out.printf(">> Waktu eksekusi: %.0f ms%n", solver.getElapsedTime());
        System.out.printf(">> Banyak iterasi yang dilakukan: %d iterasi%n", solver.getIterationCount());

        System.out.println(">> Apakah Anda ingin melakukan playback? (Ya/Tidak) :");
        System.out.print("   ");
        if (isYes(input.readRequiredLine())) {
            runPlayback(input, map, steps);
        }

        System.out.println(">> Apakah Anda ingin menyimpan solusi? (Ya/Tidak) :");
        System.out.print("   ");
        if (isYes(input.readRequiredLine())) {
            System.out.println(">> Masukkan file output :");
            System.out.print("   ");
            Path outputPath = Paths.get(input.readRequiredLine()).toAbsolutePath();
            saveSolution(outputPath, solutionLines, solver);
            System.out.println(">> Solusi disimpan pada " + outputPath);
        }
    }

    private static Evaluator chooseEvaluator(String input) {
        String normalized = input.toUpperCase();
        switch (normalized) {
            case "UCS":
                return Solver.UCS;
            case "GBFS":
                return Solver.GBFS;
            case "A*":
            case "ASTAR":
            case "A":
                return Solver.A_STAR;
            default:
                throw new IllegalArgumentException("Algoritma tidak dikenali: " + input);
        }
    }

    private static Heuristic chooseHeuristic(String input) {
        String normalized = input.toUpperCase();
        switch (normalized) {
            case "H1":
            case "H2":
            case "H3":
                return Solver.EUCLIDEAN;
            default:
                throw new IllegalArgumentException("Heuristic tidak dikenali: " + input);
        }
    }

    private static List<String> buildSolutionOutput(PuzzleMap map, Solver solver, List<SolverNode> steps) {
        List<String> lines = new ArrayList<>();
        if (steps.isEmpty()) {
            lines.add("Solusi Tidak Ditemukan");
            return lines;
        }

        SolverNode finalNode = steps.get(steps.size() - 1);
        lines.add("Solusi Yang Ditemukan : " + solver.getSolutionSequence());
        lines.add("Cost dari Solusi : " + finalNode.getGValue());
        lines.add("Initial");
        lines.add(steps.get(0).getState().visualize(map).stripTrailing());

        for (int i = 1; i < steps.size(); i++) {
            SolverNode step = steps.get(i);
            lines.add("");
            lines.add("Step " + i + " : " + step.getDirection().toChar());
            lines.add(step.getState().visualize(map).stripTrailing());
        }
        return lines;
    }

    private static void printLines(List<String> lines) {
        for (String line : lines) {
            System.out.println(line);
        }
    }

    private static boolean isYes(String input) {
        return input != null && input.trim().equalsIgnoreCase("Ya");
    }

    private static void runPlayback(ConsoleInput input, PuzzleMap map, List<SolverNode> steps) throws IOException {
        if (steps.isEmpty()) {
            System.out.println("Tidak ada solusi untuk playback");
            return;
        }

        int currentStep = 0;
        boolean playing = true;
        System.out.println(">> Playback: masukkan NEXT, PREV, nomor step, atau QUIT");
        printPlaybackStep(map, steps, currentStep);

        while (playing) {
            System.out.println(">> Command playback (NEXT/PREV/[step]/QUIT) :");
            System.out.print("   ");
            String command = input.readRequiredLine();
            switch (command.toUpperCase()) {
                case "NEXT":
                    currentStep = Math.min(steps.size() - 1, currentStep + 1);
                    printPlaybackStep(map, steps, currentStep);
                    break;
                case "PREV":
                    currentStep = Math.max(0, currentStep - 1);
                    printPlaybackStep(map, steps, currentStep);
                    break;
                case "QUIT":
                    playing = false;
                    break;
                default:
                    currentStep = parsePlaybackStep(command, steps.size());
                    printPlaybackStep(map, steps, currentStep);
                    break;
            }
        }
    }

    private static int parsePlaybackStep(String input, int stepCount) {
        int step;
        try {
            step = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Command playback tidak dikenali: " + input);
        }
        if (step < 0 || step >= stepCount) {
            throw new IllegalArgumentException("Step tidak tersedia");
        }
        return step;
    }

    private static void printPlaybackStep(PuzzleMap map, List<SolverNode> steps, int stepNumber) {
        if (steps.isEmpty()) {
            System.out.println("Tidak ada solusi untuk playback");
            return;
        }
        if (stepNumber < 0 || stepNumber >= steps.size()) {
            System.out.println("Step tidak tersedia");
            return;
        }
        SolverNode step = steps.get(stepNumber);
        if (stepNumber == 0) {
            System.out.println("Initial");
        } else {
            System.out.println("Step " + stepNumber + " : " + step.getDirection().toChar());
        }
        System.out.println(step.getState().visualize(map).stripTrailing());
    }

    private static void saveSolution(Path outputPath, List<String> solutionLines, Solver solver) throws IOException {
        List<String> lines = new ArrayList<>(solutionLines);
        lines.add("");
        lines.add(String.format(">> Waktu eksekusi: %.0f ms", solver.getElapsedTime()));
        lines.add(String.format(">> Banyak iterasi yang dilakukan: %d iterasi", solver.getIterationCount()));
        Files.write(outputPath, lines);
    }

    private static class ConsoleInput {
        private final InputStream input;

        ConsoleInput(InputStream input) {
            this.input = input;
        }

        String readRequiredLine() throws IOException {
            String line = readLine();
            while (line != null && line.trim().isEmpty()) {
                line = readLine();
            }
            if (line == null) {
                throw new IOException("Input berakhir");
            }
            return line.trim();
        }

        private String readLine() throws IOException {
            StringBuilder result = new StringBuilder();
            int value;
            while ((value = input.read()) != -1) {
                if (value == '\n') {
                    break;
                }
                if (value != '\r') {
                    result.append((char) value);
                }
            }
            if (value == -1 && result.length() == 0) {
                return null;
            }
            return result.toString();
        }
    }
}
