package org.jmitchell238.aoc.aoc2026.day00;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class Day00Tests {

    @Test
    void Day00Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day00Part1Input = "src/test/java/org/jmitchell238/aoc/aoc2026/day00/input_test_part1.txt";

        // Assert
        int expected = -1;

        // Act
        assertThat(Day00.part1(day00Part1Input))
                .isEqualTo(expected);
    }

    @Test
    void Day00Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day00Part1Input = "src/main/java/org/jmitchell238/aoc/aoc2026/day00/input.txt";

        // Assert
        int expected = -1;

        // Act
        assertThat(Day00.part1(day00Part1Input))
                .isEqualTo(expected);
    }

    @Test
    void Day00Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day00Part2Input = "src/test/java/org/jmitchell238/aoc/aoc2026/day00/input_test_part2.txt";

        // Assert
        int expected = -1;

        // Act
        assertThat(Day00.part2(day00Part2Input))
                .isEqualTo(expected);
    }

    @Test
    void Day00Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day00Part2Input = "src/main/java/org/jmitchell238/aoc/aoc2026/day00/input.txt";

        // Assert
        int expected = -1;

        // Act
        assertThat(Day00.part2(day00Part2Input)).isEqualTo(expected);
    }
}
