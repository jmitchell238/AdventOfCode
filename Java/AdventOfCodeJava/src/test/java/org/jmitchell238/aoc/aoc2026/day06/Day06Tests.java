package org.jmitchell238.aoc.aoc2026.day06;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class Day06Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day06/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day06/input.txt";

    @Test
    void Day06Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day06Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 6L;

        // Act
        assertThat(Day06.part1(day06Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day06Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day06Part1Input = REAL_INPUT;

        // Assert
        long expected = 1352L;

        // Act
        assertThat(Day06.part1(day06Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day06Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day06Part2Input = TEST_DIR + "input_test_part2.txt";
        Map<Integer, Day06.Point> placements =
                Map.of(1, new Day06.Point(11, 20), 2, new Day06.Point(10, 22), 3, new Day06.Point(12, 20));

        // Assert
        String expected = "12,22";

        // Act
        assertThat(Day06.part2(day06Part2Input, placements, 7)).isEqualTo(expected);
    }

    @Test
    void Day06Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day06Part2Input = REAL_INPUT;

        // Assert
        String expected = "34,55";

        // Act
        assertThat(Day06.part2(day06Part2Input)).isEqualTo(expected);
    }
}
