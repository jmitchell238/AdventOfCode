package org.jmitchell238.aoc.aoc2026.day04;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 4: Perilous Pier
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> Each line is a barcode of colors (r, o, y, g, b, v) with ? where a color can't be read. The
 * printer repeats a list of instructions until the barcode is long enough. Find the shortest list that matches every
 * known color, for each barcode, and add up the lengths. (Example answer: 16.)
 *
 * <p><b>Part 2:</b> The lines were never separate barcodes, they're one long barcode broken up by newlines.
 * Join them all together and find the fewest instructions for that one barcode. (Example answer: 16.)
 *
 * <p>parse() reads the file once, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day04 {

    // Logging flags (same pattern every day):
    //   DEBUGGING = the big picture: the parsed data, each result found
    //   VERBOSE   = the nitty-gritty: every line read and every single check along the way
    // Turn on VERBOSE with a small test file; on the real input it prints a LOT of lines.
    // Anything logged inside a hot loop goes through a logXxx helper that returns early when
    // its flag is off, so the message never even gets built unless I asked for it.
    private static final boolean DEBUGGING = false;
    private static final boolean VERBOSE = false;

    // a ? is a color nobody could read, so it can be anything
    private static final char UNKNOWN = '?';

    @SuppressWarnings("unused")
    static void main(String[] args) {
        run();
    }

    public static void run() {
        log(LogLevel.INFO, true, "--- Day 04: Perilous Pier ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day04/input.txt";

        // Parse once, reuse the same data for both parts.
        List<String> barcodes = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(barcodes));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(barcodes));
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
     * Read the input file once. Each line is one barcode (Part 2 glues them back together).
     */
    private static List<String> parse(String inputFile) {
        List<String> barcodes = readNonBlankLines(inputFile, VERBOSE);
        log(LogLevel.DEBUG, DEBUGGING, "Read " + barcodes.size() + " lines");
        return barcodes;
    }

    // endregion

    // region : Solving (read the data, never modify it)

    static long solvePart1(List<String> barcodes) {
        long total = 0;

        // every line is its own barcode, add up the fewest instructions for each one
        for (String barcode : barcodes) {
            total += fewestInstructions(barcode);
        }

        return total;
    }

    static long solvePart2(List<String> barcodes) {
        // the lines were never separate barcodes, glue them back into one long one
        String fullBarcode = String.join("", barcodes);
        log(LogLevel.DEBUG, DEBUGGING, "Joined barcode is " + fullBarcode.length() + " long");

        return fewestInstructions(fullBarcode);
    }

    // the shortest pattern length that fits this ONE barcode
    private static int fewestInstructions(String barcode) {
        // all ?'s = any single color works
        if (barcode.replace(String.valueOf(UNKNOWN), "").isEmpty()) {
            logFewest(barcode, 1, 1);
            return 1;
        }

        // every color in the barcode needs its own instruction, so nothing shorter than this can work
        int startLength = countColors(barcode);

        // try startLength, then +1 each time, the first one that works is the minimum
        for (int length = startLength; length <= barcode.length(); length++) {
            if (lengthWorks(barcode, length)) {
                logFewest(barcode, startLength, length);
                return length;
            }
        }

        // never actually reached: the full barcode length always works
        return barcode.length();
    }

    // how many DIFFERENT real colors are in the barcode (?'s don't count)
    private static int countColors(String barcode) {
        Set<Character> colors = new HashSet<>(); // a Set ignores duplicates

        for (char letter : barcode.toCharArray()) {
            if (letter != UNKNOWN) {
                colors.add(letter);
            }
        }

        return colors.size();
    }

    // does a pattern of this length fit the barcode? (the column check)
    private static boolean lengthWorks(String barcode, int length) {
        // one slot per column (one per instruction), all ? until a real color shows up
        char[] slots = new char[length];
        Arrays.fill(slots, UNKNOWN);

        for (int position = 0; position < barcode.length(); position++) {
            char letter = barcode.charAt(position);

            // which column this letter lands in (dealing cards into "length" piles)
            int column = position % length;

            // two different colors in one column = one instruction can't print both
            if (!letterFitsColumn(slots, letter, column)) {
                logClash(length, position, column, slots[column], letter);
                return false;
            }
        }

        // made it through every letter with no clashes
        logLengthWorks(length, slots);
        return true;
    }

    // true = this letter is fine in its column (and saves it if it's the column's first real color)
    // false = clash, the column already has a different color
    private static boolean letterFitsColumn(char[] slots, char letter, int column) {
        // letter is ? -> can't clash with anything
        if (letter == UNKNOWN) {
            return true;
        }

        // slot is still ? -> first real color for this column, save it
        if (slots[column] == UNKNOWN) {
            slots[column] = letter;
            return true;
        }

        // slot already has a color -> fine only if it's the same one
        return slots[column] == letter;
    }

    // endregion

    // region : Logging helpers (DEBUGGING = big picture, VERBOSE = every step)

    // DEBUGGING: one line per barcode with its answer
    private static void logFewest(String barcode, int startLength, int fewest) {
        if (!DEBUGGING) {
            return;
        }
        log(LogLevel.DEBUG, true, shortBarcode(barcode) + " -> started at " + startLength + ", fewest = " + fewest);
    }

    // VERBOSE: the exact spot where a length failed
    private static void logClash(int length, int position, int column, char slotColor, char letter) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "  length " + length + ": clash at position " + position
                + " (column " + column + " already has " + slotColor + ", found " + letter + ")");
    }

    // VERBOSE: a length that worked, plus the pattern it found (? = any color)
    private static void logLengthWorks(int length, char[] slots) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "  length " + length + ": works, pattern " + new String(slots));
    }

    // the Part 2 barcode is huge, so only show the start of long ones
    private static String shortBarcode(String barcode) {
        int maxShown = 40;
        if (barcode.length() <= maxShown) {
            return barcode;
        }
        return barcode.substring(0, maxShown) + "... (" + barcode.length() + " long)";
    }

    // endregion
}
