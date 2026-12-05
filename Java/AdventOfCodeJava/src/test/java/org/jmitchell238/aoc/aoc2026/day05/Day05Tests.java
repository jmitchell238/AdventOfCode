package org.jmitchell238.aoc.aoc2026.day05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class Day05Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day05/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day05/input.txt";

    @Test
    void Day05Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day05Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 4268L;

        // Act
        assertThat(Day05.part1(day05Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day05Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day05Part1Input = REAL_INPUT;

        // Assert
        long expected = 17676L;

        // Act
        assertThat(Day05.part1(day05Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day05Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day05Part2Input = TEST_DIR + "input_test_part2.txt";

        // Assert
        long expected = 35332647L;

        // Act
        assertThat(Day05.part2(day05Part2Input)).isEqualTo(expected);
    }

    @Test
    void Day05Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day05Part2Input = REAL_INPUT;

        // Assert
        long expected = 40180768L;

        // Act
        assertThat(Day05.part2(day05Part2Input)).isEqualTo(expected);
    }
}
