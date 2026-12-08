package org.jmitchell238.aoc.aoc2026.day06;

import org.jmitchell238.aoc.generalutilities.LogLevel;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

/**
 * Advent of Code 2026 - Day 6: Obscured Airfield
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> Untangle the wire list into a square grid of lights and find the ID of the
 * light in the exact middle (the only light the same number of steps from all 4 corners).
 *
 * <p><b>Part 2:</b> (short summary here)
 *
 * <p>parse() reads the file once, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day06 {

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
        log(LogLevel.INFO, true, "--- Day 06: Obscured Airfield ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day06/input.txt";

        // Parse once, reuse the same data for both parts.
        Map<Integer, Set<Integer>> wires = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(wires));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(wires));
    }

    // region : Wrappers used by the tests (path in -> answer out)

    public static long part1(String inputFile) {
        return solvePart1(parse(inputFile));
    }

    public static long part2(String inputFile) {
        return solvePart2(parse(inputFile));
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(Map<Integer, Set<Integer>> wires) {
        List<Integer> corners = findCorners(wires);

        // one bfs per corner: steps from that corner to every light
        List<Map<Integer, Integer>> stepsFromEachCorner = new ArrayList<>();
        for (int corner : corners) {
            stepsFromEachCorner.add(stepsFrom(wires, corner));
        }

        // the middle light is the only one the same number of steps from every corner
        for (int light : wires.keySet()) {
            if (isSameStepsFromEveryCorner(stepsFromEachCorner, light)) {
                log(LogLevel.DEBUG, DEBUGGING, "Middle light: " + light);
                return light;
            }
        }

        return -1;
    }

    static long solvePart2(Map<Integer, Set<Integer>> wires) {
        return -1;
    }

    // endregion

    // region : Parsing (knows nothing about Part 1 or Part 2)

    /**
     * Read the input file once and turn it into whatever data structure both parts need.
     * Change the return type to fit the puzzle (a Map, a grid, a record, ...).
     */
    private static Map<Integer, Set<Integer>> parse(String inputFile) {
        Map<Integer, Set<Integer>> wires = new HashMap<>();
        List<String> lines = readNonBlankLines(inputFile, VERBOSE);

        for (String line : lines) {
            String[] lineParts = line.split("-");
            int light = Integer.parseInt(lineParts[0]);
            String[] neighborIds = lineParts[1].split(",");

            for (String neighborId : neighborIds) {
                int neighbor = Integer.parseInt(neighborId);

                // a wire goes both ways, so record it from both ends
                wires.computeIfAbsent(light, k -> new HashSet<>()).add(neighbor);
                wires.computeIfAbsent(neighbor, k -> new HashSet<>()).add(light);
            }
        }

        log(LogLevel.DEBUG, DEBUGGING, "Wires: " + wires);
        return wires;
    }

    // endregion

    // region : Helpers

    /** Corners are the only lights with exactly 2 wires, and a square grid has exactly 4. */
    private static List<Integer> findCorners(Map<Integer, Set<Integer>> wires) {
        List<Integer> corners = new ArrayList<>();

        for (Map.Entry<Integer, Set<Integer>> entry : wires.entrySet()) {
            if (entry.getValue().size() == 2) {
                corners.add(entry.getKey());
            }

            // found them all, no need to keep looking
            if (corners.size() == 4) {
                break;
            }
        }

        log(LogLevel.DEBUG, DEBUGGING, "Corners: " + corners);
        return corners;
    }

    private static boolean isSameStepsFromEveryCorner(List<Map<Integer, Integer>> stepsFromEachCorner, int light) {
        int firstCornerSteps = stepsFromEachCorner.getFirst().get(light);

        for (Map<Integer, Integer> cornerSteps : stepsFromEachCorner) {
            if (cornerSteps.get(light) != firstCornerSteps) {
                return false;
            }
        }

        return true;
    }

    // endregion

    // region : BFS (breadth first search)

    /**
     * Ripple out from one light and count how many steps it takes to reach every other light.
     * Returns light -> steps from start.
     */
    private static Map<Integer, Integer> stepsFrom(Map<Integer, Set<Integer>> wires, int start) {
        Map<Integer, Integer> steps = new HashMap<>();
        steps.put(start, 0);

        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int light = queue.poll();

            for (int neighbor : wires.get(light)) {
                if (haveNotSeenThisNeighbor(steps, neighbor)) {
                    // one ring further out than the light we came from
                    steps.put(neighbor, steps.get(light) + 1);
                    queue.add(neighbor);
                }
            }
        }

        return steps;
    }

    private static boolean haveNotSeenThisNeighbor(Map<Integer, Integer> steps, int neighbor) {
        return !steps.containsKey(neighbor);
    }

    // endregion
}
