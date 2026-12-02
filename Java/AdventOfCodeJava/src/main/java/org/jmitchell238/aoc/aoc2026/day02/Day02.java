package org.jmitchell238.aoc.aoc2026.day02;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readFileAndProcessEachLine;

import java.util.ArrayList;
import java.util.List;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 2: Title
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> (short summary here)
 *
 * <p><b>Part 2:</b> (short summary here)
 *
 * <p>Structure: {@code parse} reads the file ONCE into a data structure. {@code solvePart1} and
 * {@code solvePart2} only read that data (they never change it), so there is no shared state to reset. The
 * {@code part1(path)} / {@code part2(path)} wrappers exist so tests can call each part with a file path.
 */
@SuppressWarnings({"java:S106"})
public class Day02 {

    // Configuration flags
    private static final Boolean DEBUGGING = false;
    private static final Boolean VERBOSE = false;

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("\n--- Day 02: Title ---\n");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day02/input.txt";

        // Parse once, reuse the same data for both parts.
        List<String> data = parse(input);

        System.out.println("Part 1: Answer: " + solvePart1(data));
        System.out.println("Part 2: Answer: " + solvePart2(data));
    }

    // region : Wrappers used by the tests (path in -> answer out)

    public static long part1(String inputFile) {
        return solvePart1(parse(inputFile));
    }

    public static long part2(String inputFile) {
        return solvePart2(parse(inputFile));
    }

    // endregion

    // region : Parsing (knows nothing about Part 1 or Part 2)

    /**
     * Read the input file once and turn it into whatever data structure both parts need.
     * Change the return type to fit the puzzle (a Map, a grid, a record, ...).
     */
    private static List<String> parse(String inputFile) {
        List<String> lines = new ArrayList<>();
        readFileAndProcessEachLine(inputFile, line -> {
            // Log the raw line if verbose logging is enabled
            log(LogLevel.VERBOSE, VERBOSE, "Read line: " + line);

            if (line.isBlank()) {
                return; // skip blank lines
            }

            // Parse the line if needed (e.g., "move north 10")
            lines.add(line.trim());
        });
        return lines;
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(List<String> data) {
        return -1;
    }

    static long solvePart2(List<String> data) {
        return -1;
    }

    // endregion
}
