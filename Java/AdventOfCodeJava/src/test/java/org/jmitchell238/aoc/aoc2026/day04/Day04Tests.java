package org.jmitchell238.aoc.aoc2026.day04;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day04Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day04/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day04/input.txt";

    @Test
    @Disabled("Answer not known yet")
    void Day04Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        // TODO: set expected to the real answer and remove @Disabled
        long expected = -1L;

        // Act
        assertThat(Day04.part1(day04Part1Input)).isEqualTo(expected);
    }

    @Test
    @Disabled("Answer not known yet")
    void Day04Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part1Input = REAL_INPUT;

        // Assert
        // TODO: set expected to the real answer and remove @Disabled
        long expected = -1L;

        // Act
        assertThat(Day04.part1(day04Part1Input)).isEqualTo(expected);
    }

    @Test
    @Disabled("Answer not known yet")
    void Day04Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part2Input = TEST_DIR + "input_test_part2.txt";

        // Assert
        // TODO: set expected to the real answer and remove @Disabled
        long expected = -1L;

        // Act
        assertThat(Day04.part2(day04Part2Input)).isEqualTo(expected);
    }

    @Test
    @Disabled("Answer not known yet")
    void Day04Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part2Input = REAL_INPUT;

        // Assert
        // TODO: set expected to the real answer and remove @Disabled
        long expected = -1L;

        // Act
        assertThat(Day04.part2(day04Part2Input)).isEqualTo(expected);
    }
}
