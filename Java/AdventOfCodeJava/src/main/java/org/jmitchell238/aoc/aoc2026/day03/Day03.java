package org.jmitchell238.aoc.aoc2026.day03;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 3: Foggy Forest
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> The input is a grid of trees (#) and ground (.). Count every grid-aligned square, of any
 * size, that has a tree on all four corners. (Example answer: 5.)
 *
 * <p><b>Part 2:</b> Same map, but squares may be rotated at any angle. Count every set of four trees that
 * forms a true square, tilted or not. (Example answer: 6.)
 *
 * <p>parse() reads the file once into a Grid, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day03 {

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
        log(LogLevel.INFO, true, "--- Day 03: Foggy Forest ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day03/input.txt";

        // Parse once, reuse the same data for both parts.
        Grid grid = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(grid));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(grid));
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
     * Read the input file once and turn it into a Grid of trees and ground.
     */
    private static Grid parse(String inputFile) {
        return Grid.from(readNonBlankLines(inputFile, VERBOSE));
    }

    // endregion

    // region : Solving (read the grid, never modify it)

    static long solvePart1(Grid grid) {
        logGrid(grid);

        int totalSquares = 0;

        // last row and last column can never be a top-left corner, so stop 1 short
        for (int column = 0; column < grid.columns() - 1; column++) {
            for (int row = 0; row < grid.rows() - 1; row++) {
                Position topCorner = new Position(row, column);

                // no tree here = no square can start here
                if (!grid.isTree(topCorner)) {
                    continue;
                }

                // biggest square that still fits before hitting the right OR bottom edge
                int roomBeforeAnEdge = Math.min(grid.columns() - topCorner.column(), grid.rows() - topCorner.row());
                logTopCorner(topCorner);

                // increase squareSize +1 until reaching the edge
                for (int squareSize = 1; squareSize < roomBeforeAnEdge; squareSize++) {
                    Position topRightCorner = topCorner.plus(0, squareSize);
                    Position bottomLeftCorner = topCorner.plus(squareSize, 0);
                    Position bottomRightCorner = topCorner.plus(squareSize, squareSize);
                    logSizeCheck(grid, squareSize, topCorner, topRightCorner, bottomRightCorner, bottomLeftCorner);

                    // && stops at the first corner that isn't a tree
                    if (grid.isTree(topRightCorner) && grid.isTree(bottomLeftCorner) && grid.isTree(bottomRightCorner)) {
                        totalSquares++;
                        logSquare(topCorner, topRightCorner, bottomRightCorner, bottomLeftCorner, totalSquares);
                    }
                }
            }
        }

        return totalSquares;
    }

    static long solvePart2(Grid grid) {
        logGrid(grid);

        int totalSquares = 0;

        // squares can tilt now, so the top corner could be anywhere (even the last column)
        for (int column = 0; column < grid.columns(); column++) {
            for (int row = 0; row < grid.rows(); row++) {
                Position topCorner = new Position(row, column);

                // no tree here = no square can start here
                if (!grid.isTree(topCorner)) {
                    continue;
                }

                logTopCorner(topCorner);
                totalSquares += countSquaresWithTopCorner(grid, topCorner, totalSquares);
            }
        }

        return totalSquares;
    }

    // counts every square (flat or tilted) that has its top corner at topCorner
    // totalSoFar is only used so the debug output can number the squares
    private static int countSquaresWithTopCorner(Grid grid, Position topCorner, int totalSoFar) {
        int squaresFound = 0;

        // first side of the square goes DOWN rowsDown and RIGHT columnsRight
        // rowsDown = 0 is a flat side (same as part 1), rowsDown > 0 tilts it
        // columnsRight starts at 1 so each square only gets counted once
        for (int rowsDown = 0; rowsDown < grid.rows(); rowsDown++) {
            for (int columnsRight = 1; columnsRight < grid.columns(); columnsRight++) {
                // turning a side 90 degrees: swap rowsDown and columnsRight, and go LEFT instead of right
                Position secondCorner = topCorner.plus(rowsDown, columnsRight);
                Position thirdCorner = secondCorner.plus(columnsRight, -rowsDown);
                Position fourthCorner = topCorner.plus(columnsRight, -rowsDown);
                logStepCheck(grid, rowsDown, columnsRight, topCorner, secondCorner, thirdCorner, fourthCorner);

                // off the grid counts as "not a tree", so no bounds checks needed here
                if (grid.isTree(secondCorner) && grid.isTree(thirdCorner) && grid.isTree(fourthCorner)) {
                    squaresFound++;
                    logSquare(topCorner, secondCorner, thirdCorner, fourthCorner, totalSoFar + squaresFound);
                }
            }
        }

        return squaresFound;
    }

    // endregion

    // region : Logging helpers (DEBUGGING = big picture, VERBOSE = every step)

    // DEBUGGING: prints the map with row and column numbers so I can find any (row, column) by eye
    // built as one big string so DEBUG only shows once above the whole map, not on every row
    private static void logGrid(Grid grid) {
        if (!DEBUGGING) {
            return;
        }

        StringBuilder map = new StringBuilder();
        map.append("Grid is ").append(grid.rows()).append(" rows x ").append(grid.columns()).append(" columns\n");

        map.append("     ");
        for (int column = 0; column < grid.columns(); column++) {
            map.append(column % 10);
        }
        map.append("\n");

        for (int row = 0; row < grid.rows(); row++) {
            map.append(String.format("%3d  ", row));
            for (int column = 0; column < grid.columns(); column++) {
                map.append(grid.isTree(new Position(row, column)) ? '#' : '.');
            }
            map.append("\n");
        }

        log(LogLevel.DEBUG, true, map.toString());
    }

    // DEBUGGING: one line per square found (corners go around the square in order)
    private static void logSquare(Position firstCorner, Position secondCorner, Position thirdCorner, Position fourthCorner, int squareNumber) {
        log(LogLevel.DEBUG, DEBUGGING, "Square #" + squareNumber + ": "
                + positionText(firstCorner) + " " + positionText(secondCorner) + " " + positionText(thirdCorner) + " " + positionText(fourthCorner));
    }

    // VERBOSE: which tree we're using as the top corner right now
    private static void logTopCorner(Position topCorner) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "Top corner " + positionText(topCorner));
    }

    // VERBOSE (part 1): every square size we try from a top corner, and what's at each corner
    private static void logSizeCheck(Grid grid, int squareSize, Position firstCorner, Position secondCorner,
                                     Position thirdCorner, Position fourthCorner) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "  size " + squareSize + ": "
                + cornerText(grid, firstCorner) + " " + cornerText(grid, secondCorner) + " "
                + cornerText(grid, thirdCorner) + " " + cornerText(grid, fourthCorner));
    }

    // VERBOSE (part 2): every first-side step we try from a top corner, and what's at each corner
    private static void logStepCheck(Grid grid, int rowsDown, int columnsRight, Position firstCorner,
                                     Position secondCorner, Position thirdCorner, Position fourthCorner) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "  down " + rowsDown + ", right " + columnsRight + ": "
                + cornerText(grid, firstCorner) + " " + cornerText(grid, secondCorner) + " "
                + cornerText(grid, thirdCorner) + " " + cornerText(grid, fourthCorner));
    }

    // (row,column) plus what's there: tree, ground, or off the map
    private static String cornerText(Grid grid, Position position) {
        if (!grid.inBounds(position)) {
            return positionText(position) + "=off";
        }
        return positionText(position) + (grid.isTree(position) ? "=tree" : "=ground");
    }

    // just (row,column) so the log lines stay short
    private static String positionText(Position position) {
        return "(" + position.row() + "," + position.column() + ")";
    }

    // endregion
}
