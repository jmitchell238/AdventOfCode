package org.jmitchell238.aoc.aoc2026.day01;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readFileAndProcessEachLine;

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
 * <p>Structure: {@code parse} reads the file ONCE into a map of ID -> count. {@code solvePart1} and
 * {@code solvePart2} only read that map (they never change it), so there is no shared state to reset. The
 * {@code part1(path)} / {@code part2(path)} wrappers exist so tests can call each part with a file path.
 */
@SuppressWarnings({"java:S106"})
public class Day01 {

    // Configuration flags
    private static final Boolean DEBUGGING = false;
    private static final Boolean VERBOSE = false;

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("\n--- Day 01: Dusty Shed ---\n");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day01/input.txt";
//        String input = "src/test/java/org/jmitchell238/aoc/aoc2026/day01/input_test_part1.txt";

        // Parse once, reuse the same counts for both parts.
        Map<Integer, Integer> occuranceMap = parse(input);

        System.out.println("Part 1: Answer: " + solvePart1(occuranceMap));
        System.out.println("Part 2: Answer: " + solvePart2(occuranceMap));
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
        // Hashmap to hold each number and the occurences
        Map<Integer, Integer> occuranceMap = new HashMap<>();

        readFileAndProcessEachLine(inputFile, line -> {
            // Log the raw line if verbose logging is enabled
            log(LogLevel.VERBOSE, VERBOSE, "Read line: " + line);
            if (line.isBlank()) {
                return; // skip trailing blank lines
            }
            var number = Integer.parseInt(line.trim());

            // Add 1 to this number's count (starting at 0 if we haven't seen it yet)
            occuranceMap.put(number, occuranceMap.getOrDefault(number, 0) + 1);
        });

        return occuranceMap;
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(Map<Integer, Integer> occuranceMap) {
        // Find the 3 values with the highest count:
        // sort the map entries by count (highest first) and keep the first 3.
        List<Map.Entry<Integer, Integer>> topThree = occuranceMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();

        log(LogLevel.DEBUG, DEBUGGING, "Top three (id=count): " + topThree);

        // Multiply the three IDs together. Use long so a big product doesn't overflow.
        long product = 1;
        for (Map.Entry<Integer, Integer> entry : topThree) {
            product *= entry.getKey();
        }
        return product;
    }

    static long solvePart2(Map<Integer, Integer> occuranceMap) {
        // Find the 3 values with the least count:
        // sort the map entries by count (lowest first) and keep the first 3.
        List<Map.Entry<Integer, Integer>> bottomThree = occuranceMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(3)
                .toList();

        log(LogLevel.DEBUG, DEBUGGING, "Bottom three (id=count): " + bottomThree);

        // Multiply the three IDs together. Use long so a big product doesn't overflow.
        long product = 1;
        for (Map.Entry<Integer, Integer> entry : bottomThree) {
            product *= entry.getKey();
        }
        return product;
    }

    // endregion
}
