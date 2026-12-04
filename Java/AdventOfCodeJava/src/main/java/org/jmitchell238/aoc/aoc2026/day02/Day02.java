package org.jmitchell238.aoc.aoc2026.day02;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import java.util.Arrays;
import java.util.List;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 2: Fulminating Farmland
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> Waypoints repeat forever in six colors (roygbv) and the robot starts on red. For each
 * letter in the program, move forward to the NEXT waypoint of that color (same color = a full lap of 6) and
 * add up every distance. (Example answer: 16.)
 *
 * <p><b>Part 2:</b> Same colors, but the order doesn't matter anymore. Use every letter exactly once and
 * pick the order that makes the totalDistance distance as big as possible. (Example answer: 32.)
 *
 * <p>parse() reads the file once, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day02 {

    // Logging flags (same pattern every day):
    //   DEBUGGING = the big picture: the parsed data, each result found
    //   VERBOSE   = the nitty gritty: every line read and every single check along the way
    // Turn on VERBOSE with a small test map; on the real input it prints millions of lines.
    // Anything logged inside a hot loop goes through a logXxx helper that returns early when
    // its flag is off, so the message never even gets built unless I asked for it.
    private static final boolean DEBUGGING = false;
    private static final boolean VERBOSE = false;

    private static final String COLORS = "roygbv"; // the repeating track, in order

    @SuppressWarnings("unused")
    static void main(String[] args) {
        run();
    }

    public static void run() {
        log(LogLevel.INFO, true, "--- Day 02: Fulminating Farmland ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day02/input.txt";

        // Parse once, reuse the same data for both parts.
        List<String> programLines = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(programLines));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(programLines));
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
     * Read the input file once. The program could be split over more than one line.
     */
    private static List<String> parse(String inputFile) {
        return readNonBlankLines(inputFile, VERBOSE);
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(List<String> programLines) {
        String program = String.join("", programLines); // all lines as one long program

        log(LogLevel.DEBUG, DEBUGGING, "Program has " + program.length() + " moves");

        int currentColor = 0; // the robot starts on red
        long totalDistance = 0;

        for (char colorLetter : program.toCharArray()) {
            int targetColor = COLORS.indexOf(colorLetter);
            if (targetColor < 0) {
                throw new IllegalArgumentException("Unknown color in program: " + colorLetter);
            }
            int distance = distanceToNext(currentColor, targetColor);
            log(LogLevel.VERBOSE, VERBOSE, "Move to " + colorLetter + ": distance " + distance);
            totalDistance += distance;
            currentColor = targetColor; // the robot is now standing on that color
        }
        return totalDistance;
    }

    /**
     * Distance from the color the robot is on to the NEXT waypoint of the target color.
     * Same color means a full lap (6), never 0.
     */
    static int distanceToNext(int currentColor, int targetColor) {
        int distance = (targetColor - currentColor + COLORS.length()) % COLORS.length();
        if (distance == 0) {
            distance = COLORS.length();
        }
        return distance;
    }

    static long solvePart2(List<String> programLines) {
        String program = String.join("", programLines); // all lines as one long program

        // order doesn't matter anymore, only how many of each color we have
        int[] colorCounts = new int[COLORS.length()];
        for (char colorLetter : program.toCharArray()) {
            int colorIndex = COLORS.indexOf(colorLetter);
            if (colorIndex < 0) {
                throw new IllegalArgumentException("Unknown color in program: " + colorLetter);
            }
            colorCounts[colorIndex]++;
        }

        log(LogLevel.DEBUG, DEBUGGING, "Program has " + program.length() + " moves");

        int currentColor = 0; // the robot starts on red
        long totalDistance = 0;

        for (int move = 0; move < program.length(); move++) {
            // try the furthest move first: distance 6 (same color) down to 1 (the next color)
            for (int distance = COLORS.length(); distance >= 1; distance--) {
                int landingColor = (currentColor + distance) % COLORS.length();
                if (colorCounts[landingColor] > 0) {
                    log(LogLevel.VERBOSE, VERBOSE, "Pick " + COLORS.charAt(landingColor) + ": distance " + distance);
                    colorCounts[landingColor]--;
                    totalDistance += distance;
                    currentColor = landingColor;
                    break;
                }
            }
        }
        log(LogLevel.DEBUG, DEBUGGING, "Color counts left (should all be 0): " + Arrays.toString(colorCounts));
        return totalDistance;
    }

    // endregion
}
