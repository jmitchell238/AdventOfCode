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
 * <p><b>Part 2:</b> Pin lights 1, 2 and 3 at given coordinates (that fixes the rotation and flip),
 * then give the coordinates of light 2026 as {@code x,y}.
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

    /** An x,y spot on the airfield. */
    record Point(int x, int y) {
        @Override
        public String toString() {
            return x + "," + y;
        }
    }

    // where my puzzle says to pin lights 1, 2 and 3, and which light it asks about
    private static final Map<Integer, Point> REAL_PLACEMENTS =
            Map.of(1, new Point(47, 30), 2, new Point(29, 59), 3, new Point(56, 35));
    private static final int REAL_TARGET_LIGHT = 2026;

    /**
     * Lets me run just Day 6 by itself from IntelliJ.
     */
    @SuppressWarnings("unused")
    static void main(String[] args) {
        run();
    }

    /**
     * Runs Day 6 on my real input: parses it once and prints both answers.
     */
    public static void run() {
        log(LogLevel.INFO, true, "--- Day 06: Obscured Airfield ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day06/input.txt";

        // Parse once, reuse the same data for both parts.
        Map<Integer, Set<Integer>> wires = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(wires));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(wires, REAL_PLACEMENTS, REAL_TARGET_LIGHT));
    }

    // region : Wrappers used by the tests (path in -> answer out)

    /**
     * Part 1 straight from a file. The tests use this so they can hand in a path.
     */
    public static long part1(String inputFile) {
        return solvePart1(parse(inputFile));
    }

    /**
     * Part 2 straight from a file. The tests use this so they can hand in a path, plus where to
     * pin lights 1, 2 and 3 and which light to find (the example uses different ones than my input).
     */
    public static String part2(String inputFile, Map<Integer, Point> placements, int targetLight) {
        return solvePart2(parse(inputFile), placements, targetLight);
    }

    /**
     * Part 2 on my real input, with the placements my puzzle gave me.
     */
    public static String part2(String inputFile) {
        return part2(inputFile, REAL_PLACEMENTS, REAL_TARGET_LIGHT);
    }

    // endregion

    // region : Solving (read the data, never modify it)

    /**
     * Finds the light in the exact middle of the grid.
     * <p>
     * I find the 4 corners, run a BFS from each one, and the middle light is the only
     * one that's the same number of steps away from all 4 corners.
     *
     * @param wires each light and the lights it's wired to
     * @return the ID of the middle light, or -1 if I didn't find one
     */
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

    /**
     * Finds the coordinates of one light once the grid is pinned in place.
     *
     * @param wires each light and the lights it's wired to
     * @param placements where lights 1, 2 and 3 have to go
     * @param targetLight the light I want the coordinates of
     * @return its coordinates as {@code x,y}
     */
    static String solvePart2(Map<Integer, Set<Integer>> wires, Map<Integer, Point> placements, int targetLight) {
        // half 1: lay every light out on my own made-up map (corner A at 0,0)
        Map<Integer, Point> myMap = placeOnMyOwnMap(wires);

        // half 2: try all 8 ways my map can face (4 turns, each flipped or not)
        for (int way = 0; way < 8; way++) {
            // turn light 1, then work out how far to slide so it lands on its pin
            Point turnedLightOne = turnOrFlip(myMap.get(1), way);
            Point pinOne = placements.get(1);
            int slideX = pinOne.x() - turnedLightOne.x();
            int slideY = pinOne.y() - turnedLightOne.y();

            // the right way is the one where lights 2 and 3 also land on their pins
            if (landsOnPin(myMap, placements, 2, way, slideX, slideY)
                    && landsOnPin(myMap, placements, 3, way, slideX, slideY)) {
                Point answer = moveToRealPaper(myMap.get(targetLight), way, slideX, slideY);
                log(LogLevel.DEBUG, DEBUGGING, "Way " + way + ", slide " + slideX + "," + slideY
                        + " puts light " + targetLight + " at " + answer);
                return answer.toString();
            }
        }

        return "no way fits";
    }

    // endregion

    // region : Parsing (knows nothing about Part 1 or Part 2)

    /**
     * Reads the instruction manual into a map of light -> the lights it's wired to.
     * <p>
     * Each line looks like {@code 5-7,6,2}. A wire goes both ways, so I add it to both
     * lights' sets (7 is wired to 5 just as much as 5 is wired to 7).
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

    /**
     * Finds the 4 corner lights.
     * <p>
     * Corners are the only lights with exactly 2 wires (inside lights have 4, edges have 3),
     * and a square grid always has exactly 4 of them, so I stop once I have 4.
     */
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

    /**
     * Checks if this light is the same number of steps from every corner.
     * <p>
     * I grab its steps from the first corner and make sure every other corner matches.
     */
    private static boolean isSameStepsFromEveryCorner(List<Map<Integer, Integer>> stepsFromEachCorner, int light) {
        int firstCornerSteps = stepsFromEachCorner.getFirst().get(light);

        for (Map<Integer, Integer> cornerSteps : stepsFromEachCorner) {
            if (cornerSteps.get(light) != firstCornerSteps) {
                return false;
            }
        }

        return true;
    }

    /**
     * Lays every light out on my own made-up map, as row,col (x = row, y = col).
     *
     * <p>Corner A goes at 0,0 and one of its neighboring corners (B) goes at the other end of
     * row 0. Then each light's steps from A and from B tell me exactly where it goes:
     * walking A -> light -> B takes the straight walk across the top plus a detour down and
     * back up, so half the extra steps is the row, and the rest of the steps from A is the column.
     *
     * <p>This map might be turned or flipped compared to the real one. That's fine, Part 2 lines it up after.
     */
    private static Map<Integer, Point> placeOnMyOwnMap(Map<Integer, Set<Integer>> wires) {
        List<Integer> corners = findCorners(wires);
        int cornerA = corners.getFirst();
        Map<Integer, Integer> stepsFromA = stepsFrom(wires, cornerA);

        // the neighboring corners are the closest ones (the opposite corner is twice as far)
        int cornerB = -1;
        int stepsAcrossTheTop = Integer.MAX_VALUE;
        for (int corner : corners) {
            int steps = stepsFromA.get(corner);
            if (corner != cornerA && steps < stepsAcrossTheTop) {
                cornerB = corner;
                stepsAcrossTheTop = steps;
            }
        }
        Map<Integer, Integer> stepsFromB = stepsFrom(wires, cornerB);

        Map<Integer, Point> myMap = new HashMap<>();
        for (int light : wires.keySet()) {
            int fromA = stepsFromA.get(light);
            int fromB = stepsFromB.get(light);

            // the extra steps are the detour down and back up, so half of them is the row
            int row = (fromA + fromB - stepsAcrossTheTop) / 2;
            int col = fromA - row;
            myMap.put(light, new Point(row, col));
        }

        log(LogLevel.DEBUG, DEBUGGING, "Corner A: " + cornerA + ", corner B: " + cornerB + ", my map: " + myMap);
        return myMap;
    }

    /**
     * Turns or flips one spot on my map. There are 8 ways a square grid can face:
     * ways 0-3 are the 4 turns, ways 4-7 are the same 4 turns after a flip.
     */
    private static Point turnOrFlip(Point spot, int way) {
        int row = spot.x();
        int col = spot.y();

        // a flip swaps row and col (a mirror along the diagonal)
        if (way >= 4) {
            int temp = row;
            row = col;
            col = temp;
        }

        // each quarter turn: (row, col) -> (col, -row)
        for (int turn = 0; turn < way % 4; turn++) {
            int temp = row;
            row = col;
            col = -temp;
        }

        return new Point(row, col);
    }

    /** Turns/flips a spot on my map, then slides it over onto AoC's graph paper. */
    private static Point moveToRealPaper(Point spot, int way, int slideX, int slideY) {
        Point turned = turnOrFlip(spot, way);
        return new Point(turned.x() + slideX, turned.y() + slideY);
    }

    /** Checks if this light ends up exactly on its pin after the turn/flip and slide. */
    private static boolean landsOnPin(Map<Integer, Point> myMap, Map<Integer, Point> placements,
                                      int light, int way, int slideX, int slideY) {
        return moveToRealPaper(myMap.get(light), way, slideX, slideY).equals(placements.get(light));
    }

    // endregion

    // region : BFS (breadth first search)

    /**
     * BFS (breadth first search): counts the steps from start to every light.
     * <p>
     * It works like a ripple in a pond. Start is 0 steps, its neighbors are 1, their new
     * neighbors are 2, and so on. The queue is the line of lights waiting to have their
     * neighbors checked, and since new lights go to the back of the line it goes one ring at a time.
     *
     * @param wires each light and the lights it's wired to
     * @param start the light to ripple out from
     * @return light -> steps from start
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

    /**
     * If a light already has a step count, I've seen it already and its count is already the shortest.
     */
    private static boolean haveNotSeenThisNeighbor(Map<Integer, Integer> steps, int neighbor) {
        return !steps.containsKey(neighbor);
    }

    // endregion
}
