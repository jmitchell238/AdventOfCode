package org.jmitchell238.aoc.aoc2026.day02;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day02Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day02/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day02/input.txt";

    @Test
    void Day02Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange (program "obbvb")
        String day02Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 16L;

        // Act
        assertThat(Day02.part1(day02Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day02Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day02Part1Input = REAL_INPUT;

        // Assert
        long expected = 3604L;

        // Act
        assertThat(Day02.part1(day02Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day02Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day02Part2Input = TEST_DIR + "input_test_part2.txt"; // program "rybryb"

        // Assert
        long expected = 32L;

        // Act
        assertThat(Day02.part2(day02Part2Input)).isEqualTo(expected);
    }

    @Test
    void Day02Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day02Part2Input = REAL_INPUT;

        // Assert
        long expected = 5965L;

        // Act
        assertThat(Day02.part2(day02Part2Input)).isEqualTo(expected);
    }

    // region : Unit tests on the solve methods (no files needed)

    @Test
    void Day02SolvePart1_CalledWithProgramRoygbv_Expect11() {
        // Arrange
        List<String> data = List.of("roygbv");

        // Assert
        long expected = 11L;

        // Act
        assertThat(Day02.solvePart1(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart1_CalledWithProgramVbgyor_Expect30() {
        // Arrange
        List<String> data = List.of("vbgyor");

        // Assert
        long expected = 30L;

        // Act
        assertThat(Day02.solvePart1(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart1_CalledWithProgramVvvvvv_Expect35() {
        // Arrange
        List<String> data = List.of("vvvvvv");

        // Assert
        long expected = 35L;

        // Act
        assertThat(Day02.solvePart1(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart1_CalledWithProgramObbvb_Expect16() {
        // Arrange
        List<String> data = List.of("obbvb");

        // Assert
        long expected = 16L;

        // Act
        assertThat(Day02.solvePart1(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart2_CalledWithProgramRybryb_Expect32() {
        // Arrange
        List<String> data = List.of("rybryb");

        // Assert
        long expected = 32L;

        // Act
        assertThat(Day02.solvePart2(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart2_CalledWithProgramVrvbvg_Expect33() {
        // Arrange
        List<String> data = List.of("vrvbvg");

        // Assert
        long expected = 33L;

        // Act
        assertThat(Day02.solvePart2(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart2_CalledWithProgramGroovyyoyo_Expect55() {
        // Arrange
        List<String> data = List.of("groovyyoyo");

        // Assert
        long expected = 55L;

        // Act
        assertThat(Day02.solvePart2(data)).isEqualTo(expected);
    }

    @Test
    void Day02SolvePart2_CalledWithProgramRoygbvRepeatedThreeTimes_Expect103() {
        // Arrange
        List<String> data = List.of("roygbvroygbvroygbv");

        // Assert
        long expected = 103L;

        // Act
        assertThat(Day02.solvePart2(data)).isEqualTo(expected);
    }

    // endregion
}
