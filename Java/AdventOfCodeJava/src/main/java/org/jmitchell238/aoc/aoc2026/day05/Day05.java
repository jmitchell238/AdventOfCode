package org.jmitchell238.aoc.aoc2026.day05;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import java.util.List;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 5: Title
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> (short summary here)
 *
 * <p><b>Part 2:</b> (short summary here)
 *
 * <p>parse() reads the file once, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day05 {

    // Logging flags (same pattern every day):
    //   DEBUGGING = the big picture: the parsed data, each result found
    //   VERBOSE   = the nitty gritty: every line read and every single check along the way
    // Turn on VERBOSE with a small test map; on the real input it prints millions of lines.
    // Anything logged inside a hot loop goes through a logXxx helper that returns early when
    // its flag is off, so the message never even gets built unless I asked for it.
    private static final boolean DEBUGGING = false;
    private static final boolean VERBOSE = false;

    @SuppressWarnings("unused")
    static void main(String[] args) {
        run();
    }

    public static void run() {
        log(LogLevel.INFO, true, "--- Day 05: Title ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day05/input.txt";

        // Parse once, reuse the same data for both parts.
        List<String> data = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(data));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(data));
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
        return readNonBlankLines(inputFile, VERBOSE);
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
