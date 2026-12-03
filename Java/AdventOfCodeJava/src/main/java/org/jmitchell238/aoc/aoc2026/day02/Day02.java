package org.jmitchell238.aoc.aoc2026.day02;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readFileAndProcessEachLine;

import java.util.ArrayList;
import java.util.List;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 2: Fulminating Farmland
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

    private static final String COLORS = "roygbv"; // the repeating track, in order

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("\n--- Day 02: Fulminating Farmland ---\n");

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
        String program = String.join("", data); // all lines as one long program

        int current = 0; // the robot starts on red
        long total = 0;

        for (char instruction : program.toCharArray()) {
            int target = COLORS.indexOf(instruction);
            if (target < 0) {
                throw new IllegalArgumentException("Unknown color in program: " + instruction);
            }
            int distance = distanceToNext(current, target);
            log(LogLevel.DEBUG, DEBUGGING, "Move to " + instruction + ": distance " + distance);
            total += distance;
            current = target; // the robot is now standing on that color
        }
        return total;
    }

    /**
     * Distance from the current color to the NEXT waypoint of the target color.
     * Same color means a full lap (6), never 0.
     */
    static int distanceToNext(int current, int target) {
        int distance = (target - current + COLORS.length()) % COLORS.length();
        if (distance == 0) {
            distance = COLORS.length();
        }
        return distance;
    }

    static long solvePart2(List<String> data) {
        String program = String.join("", data); // all lines as one long program

        // Order no longer matters, only how many of each color we have.
        int[] counts = new int[COLORS.length()];
        for (char instruction : program.toCharArray()) {
            int color = COLORS.indexOf(instruction);
            if (color < 0) {
                throw new IllegalArgumentException("Unknown color in program: " + instruction);
            }
            counts[color]++;
        }

        int current = 0; // the robot starts on red
        long total = 0;

        for (int step = 0; step < program.length(); step++) {
            // Try the furthest move first: distance 6 (same color) down to 1 (the next color).
            for (int distance = COLORS.length(); distance >= 1; distance--) {
                int color = (current + distance) % COLORS.length();
                if (counts[color] > 0) {
                    log(LogLevel.DEBUG, DEBUGGING, "Pick " + COLORS.charAt(color) + ": distance " + distance);
                    counts[color]--;
                    total += distance;
                    current = color;
                    break;
                }
            }
        }
        return total;
    }

    // endregion
}
