package org.jmitchell238.aoc.aoc2026.day01;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 1: Dusty Shed
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> The input is a list of container IDs, one per line. Multiply together the three IDs that
 * appear most often. (Example answer: 186276.)
 *
 * <p><b>Part 2:</b> Same input. Multiply together the three IDs that appear least often. (Example answer:
 * 193050.)
 *
 * <p>parse() reads the file once into a map of ID -> how many times it shows up, then both parts just
 * read from it (nothing gets changed). part1(path) / part2(path) are only there so the tests can hand in a
 * file path.
 */
public class Day01 {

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
        log(LogLevel.INFO, true, "--- Day 01: Dusty Shed ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day01/input.txt";
//        String input = "src/test/java/org/jmitchell238/aoc/aoc2026/day01/input_test_part1.txt";

        // Parse once, reuse the same counts for both parts.
        Map<Integer, Integer> idCounts = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(idCounts));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(idCounts));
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
     * Read the input file once and count how many times each ID appears.
     */
    private static Map<Integer, Integer> parse(String inputFile) {
        // each container ID -> how many times it shows up in the list
        Map<Integer, Integer> idCounts = new HashMap<>();

        for (String line : readNonBlankLines(inputFile, VERBOSE)) {
            int containerId = Integer.parseInt(line);

            // add 1 to this ID's count (starting at 0 if we haven't seen it yet)
            idCounts.put(containerId, idCounts.getOrDefault(containerId, 0) + 1);
        }

        log(LogLevel.DEBUG, DEBUGGING, "Different IDs: " + idCounts.size());
        return idCounts;
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(Map<Integer, Integer> idCounts) {
        // Find the 3 values with the highest count:
        // sort the map entries by count (highest first) and keep the first 3.
        List<Map.Entry<Integer, Integer>> topThree = idCounts.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();

        log(LogLevel.DEBUG, DEBUGGING, "Top three (id=count): " + topThree);

        // Multiply the three IDs together. Use long so a big product doesn't overflow.
        long product = 1;
        for (Map.Entry<Integer, Integer> idAndCount : topThree) {
            product *= idAndCount.getKey();
        }
        return product;
    }

    static long solvePart2(Map<Integer, Integer> idCounts) {
        // Find the 3 values with the least count:
        // sort the map entries by count (lowest first) and keep the first 3.
        List<Map.Entry<Integer, Integer>> bottomThree = idCounts.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .toList();

        log(LogLevel.DEBUG, DEBUGGING, "Bottom three (id=count): " + bottomThree);

        // Multiply the three IDs together. Use long so a big product doesn't overflow.
        long product = 1;
        for (Map.Entry<Integer, Integer> idAndCount : bottomThree) {
            product *= idAndCount.getKey();
        }
        return product;
    }

    // endregion
}
