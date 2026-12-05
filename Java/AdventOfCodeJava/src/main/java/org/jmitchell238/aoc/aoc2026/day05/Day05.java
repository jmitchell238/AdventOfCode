package org.jmitchell238.aoc.aoc2026.day05;

import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.log;
import static org.jmitchell238.aoc.aoc2026.utilities.Utilities2026.readNonBlankLines;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.jmitchell238.aoc.generalutilities.LogLevel;

/**
 * Advent of Code 2026 - Day 5: Rhythmic Factory
 *
 * <p>Full puzzle text for both parts is in {@code Problem.md} in this folder.
 *
 * <p><b>Part 1:</b> A microwave screen starts at 0 and the input is its buttons (append, multiply, divide,
 * replace digits, octal, backspace). Find every different number reachable in at most three presses and add them
 * up. (Example answer: 4268.)
 *
 * <p><b>Part 2:</b> Same buttons, any number of presses, but the screen only shows four digits: a press that
 * would go over 9999 does nothing. Add up every number you can ever reach. (Example answer: 35332647.)
 *
 * <p>parse() reads the file once into the list of buttons, then both parts just read from it (nothing gets changed).
 * part1(path) / part2(path) are only there so the tests can hand in a file path.
 */
public class Day05 {

    // Logging flags (same pattern every day):
    //   DEBUGGING = the big picture: the parsed data, each result found
    //   VERBOSE   = the nitty-gritty: every line read and every single check along the way
    // Turn on VERBOSE with a small test file; on the real input it prints a LOT of lines.
    // Anything logged inside a hot loop goes through a logXxx helper that returns early when
    // its flag is off, so the message never even gets built unless I asked for it.
    private static final boolean DEBUGGING = false;
    private static final boolean VERBOSE = false;

    // part 1 allows at most this many button presses
    private static final int PART1_MAX_PRESSES = 3;

    // part 2's screen only shows four digits, anything bigger and the button does nothing
    private static final long PART2_MAX_SCREEN = 9999;

    // "no limit" for whichever rule a part doesn't have
    private static final int NO_PRESS_LIMIT = Integer.MAX_VALUE;
    private static final long NO_SCREEN_LIMIT = Long.MAX_VALUE;

    @SuppressWarnings("unused")
    static void main(String[] args) {
        run();
    }

    public static void run() {
        log(LogLevel.INFO, true, "--- Day 05: Rhythmic Factory ---");

        String input = "src/main/java/org/jmitchell238/aoc/aoc2026/day05/input.txt";

        // Parse once, reuse the same buttons for both parts.
        List<String> buttons = parse(input);

        log(LogLevel.INFO, true, "Part 1: Answer: " + solvePart1(buttons));
        log(LogLevel.INFO, true, "Part 2: Answer: " + solvePart2(buttons));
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
     * Read the one line of buttons, like "[9] [*9] [oct]", and take the brackets off each one
     * so the list ends up as "9", "*9", "oct".
     */
    private static List<String> parse(String inputFile) {
        String buttonLine = readNonBlankLines(inputFile, VERBOSE).getFirst();

        List<String> buttons = new ArrayList<>();
        for (String button : buttonLine.split(" ")) {
            // "[*9]" -> "*9" (drop the first and last character)
            buttons.add(button.substring(1, button.length() - 1));
        }

        log(LogLevel.DEBUG, DEBUGGING, "Buttons: " + buttons);
        return buttons;
    }

    // endregion

    // region : Solving (read the buttons, never modify them)

    static long solvePart1(List<String> buttons) {
        // at most 3 presses, the screen can show anything
        return sumOfReachableNumbers(buttons, PART1_MAX_PRESSES, NO_SCREEN_LIMIT);
    }

    static long solvePart2(List<String> buttons) {
        // as many presses as it takes, but the screen tops out at 9999
        return sumOfReachableNumbers(buttons, NO_PRESS_LIMIT, PART2_MAX_SCREEN);
    }

    // both parts are the same search, they just have different limits
    // keeps pressing every button on every new number until we run out of presses or out of new numbers
    private static long sumOfReachableNumbers(List<String> buttons, int maxPresses, long maxScreen) {
        // every number that's ever been on the screen (0 counts, that's zero presses)
        Set<Long> seenNumbers = new HashSet<>();
        seenNumbers.add(0L);

        // the numbers this round presses buttons on (round 1 starts from the 0 on the screen)
        Set<Long> currentNumbers = new HashSet<>();
        currentNumbers.add(0L);

        // stop after the last allowed press, or as soon as a round finds nothing new
        for (int press = 1; press <= maxPresses && !currentNumbers.isEmpty(); press++) {
            // only numbers we've never seen go here, so the next round doesn't redo old work
            Set<Long> nextNumbers = new HashSet<>();

            for (long screen : currentNumbers) {
                for (String button : buttons) {
                    long newScreen = pressButton(screen, button);

                    // too many digits = the button does nothing (and screen is already seen, so it's not new)
                    if (newScreen > maxScreen) {
                        newScreen = screen;
                    }

                    boolean isNew = seenNumbers.add(newScreen); // add() returns false if it was already there
                    logPress(screen, button, newScreen, isNew);

                    if (isNew) {
                        nextNumbers.add(newScreen);
                    }
                }
            }

            log(LogLevel.DEBUG, DEBUGGING, "After press " + press + ": " + nextNumbers.size()
                    + " new numbers, " + seenNumbers.size() + " seen so far");

            // next round starts from only the numbers we just found
            currentNumbers = nextNumbers;
        }

        long total = 0;
        for (long number : seenNumbers) {
            total += number;
        }

        log(LogLevel.DEBUG, DEBUGGING, "Reachable numbers: " + seenNumbers.size() + ", total: " + total);
        return total;
    }

    // what the screen shows after pressing one button (label without brackets, like "*9") on one number
    private static long pressButton(long screen, String button) {
        // oct: rewrite the number in base 8, then read those digits as a normal number (9 -> "11" -> 11)
        if (button.equals("oct")) {
            return Long.parseLong(Long.toOctalString(screen));
        }

        // bksp: dropping the last digit is the same as dividing by 10 (26 -> 2, 2 -> 0)
        if (button.equals("bksp")) {
            return screen / 10;
        }

        // *A: multiply by whatever comes after the *
        if (button.startsWith("*")) {
            return screen * numberAfterSymbol(button);
        }

        // /A: divide by whatever comes after the / (long division already rounds down)
        if (button.startsWith("/")) {
            return screen / numberAfterSymbol(button);
        }

        // A->B: swap every A digit for B, easiest done on the screen as text
        if (button.contains("->")) {
            String[] fromAndTo = button.split("->");
            String swapped = String.valueOf(screen).replace(fromAndTo[0], fromAndTo[1]);
            return Long.parseLong(swapped);
        }

        // plain number = append it, but a 0 screen just gets replaced
        if (screen == 0) {
            return Long.parseLong(button);
        }
        return Long.parseLong(screen + button);
    }

    // "*11" -> 11, "/7" -> 7 (skip the symbol in front)
    private static long numberAfterSymbol(String button) {
        return Long.parseLong(button.substring(1));
    }

    // endregion

    // region : Logging helpers (DEBUGGING = big picture, VERBOSE = every step)

    // VERBOSE: every single press, like "81 [1->9] -> 89 (new)"
    private static void logPress(long screen, String button, long newScreen, boolean isNew) {
        if (!VERBOSE) {
            return;
        }
        log(LogLevel.VERBOSE, true, "  " + screen + " [" + button + "] -> " + newScreen + (isNew ? " (new)" : ""));
    }

    // endregion
}
