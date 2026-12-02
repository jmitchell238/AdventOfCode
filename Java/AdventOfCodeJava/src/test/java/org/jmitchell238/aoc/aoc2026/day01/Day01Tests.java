package org.jmitchell238.aoc.aoc2026.day01;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class Day01Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day01/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day01/input.txt";

    @Test
    void Day01Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day01Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 186276L;

        // Act
        assertThat(Day01.part1(day01Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day01Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day01Part1Input = REAL_INPUT;

        // Assert
        long expected = 108962172L;

        // Act
        assertThat(Day01.part1(day01Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day01Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day01Part2Input = TEST_DIR + "input_test_part2.txt";

        // Assert
        long expected = 193050L;

        // Act
        assertThat(Day01.part2(day01Part2Input)).isEqualTo(expected);
    }

    @Test
    void Day01Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day01Part2Input = REAL_INPUT;

        // Assert
        long expected = 7919340L;

        // Act
        assertThat(Day01.part2(day01Part2Input)).isEqualTo(expected);
    }

    // region : Unit tests on the solve methods (no files needed)

    @Test
    void Day01SolvePart1_CalledWithCounts_ExpectProductOfThreeMostCommonIds() {
        // Arrange: id -> count
        Map<Integer, Integer> counts = Map.of(1, 5, 2, 4, 3, 3, 4, 1);

        // Assert (most common: 1, 2, 3)
        long expected = 6L;

        // Act
        assertThat(Day01.solvePart1(counts)).isEqualTo(expected);
    }

    @Test
    void Day01SolvePart2_CalledWithCounts_ExpectProductOfThreeLeastCommonIds() {
        // Arrange: id -> count
        Map<Integer, Integer> counts = Map.of(1, 5, 2, 4, 3, 3, 4, 1);

        // Assert (least common: 4, 3, 2)
        long expected = 24L;

        // Act
        assertThat(Day01.solvePart2(counts)).isEqualTo(expected);
    }

    @Test
    void Day01SolvePart1_ProductExceedsIntRange_ExpectLongResult() {
        // Arrange: three large IDs whose product is bigger than Integer.MAX_VALUE
        Map<Integer, Integer> counts = Map.of(100_000, 3, 200_000, 2, 300_000, 1);

        // Assert
        long expected = 100_000L * 200_000L * 300_000L;

        // Act
        assertThat(Day01.solvePart1(counts)).isEqualTo(expected);
    }

    // endregion
}
