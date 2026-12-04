package org.jmitchell238.aoc.aoc2026.utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import org.jmitchell238.aoc.generalutilities.LogHelper;
import org.jmitchell238.aoc.generalutilities.LogLevel;

public class Utilities2026 {

    private Utilities2026() {}

    /**
     * Open a file and call the provided action for each line.
     */
    public static void readFileAndProcessEachLine(String filePath, Consumer<String> whatToDoWithEachLine) {
        File file = new File(filePath);

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String currentLine = scanner.nextLine();
                whatToDoWithEachLine.accept(currentLine);
            }
        } catch (FileNotFoundException _) {
            logError("Input file not found: " + filePath);
        }
    }

    /**
     * Read a file into a list of lines, skipping blank lines and trimming the rest.
     * When verbose is true, every raw line gets logged as it's read.
     */
    public static List<String> readNonBlankLines(String filePath, boolean verbose) {
        List<String> lines = new ArrayList<>();

        readFileAndProcessEachLine(filePath, line -> {
            log(LogLevel.VERBOSE, verbose, "Read line: " + line);

            if (line.isBlank()) {
                return; // skip blank lines
            }

            lines.add(line.trim());
        });

        return lines;
    }

    /**
     * Log a message through SLF4J (LogHelper) if the corresponding flag is on.
     */
    public static void log(LogLevel level, boolean shouldOutput, String message) {
        LogHelper.logOutput(level, shouldOutput, message);
    }

    /**
     * Always log an error message.
     */
    public static void logError(String message) {
        LogHelper.logOutput(LogLevel.ERROR, true, message);
    }
}
