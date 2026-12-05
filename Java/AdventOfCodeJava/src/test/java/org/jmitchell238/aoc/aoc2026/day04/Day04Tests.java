package org.jmitchell238.aoc.aoc2026.day04;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day04Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day04/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day04/input.txt";

    @Test
    void Day04Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 16L;

        // Act
        assertThat(Day04.part1(day04Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day04Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part1Input = REAL_INPUT;

        // Assert
        long expected = 7909L;

        // Act
        assertThat(Day04.part1(day04Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day04Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part2Input = TEST_DIR + "input_test_part2.txt";

        // Assert
        long expected = 16L;

        // Act
        assertThat(Day04.part2(day04Part2Input)).isEqualTo(expected);
    }

    @Test
    void Day04Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day04Part2Input = REAL_INPUT;

        // Assert
        long expected = 1989L;

        // Act
        assertThat(Day04.part2(day04Part2Input)).isEqualTo(expected);
    }

    // region : Unit tests on the solve methods (no files needed)

    @Test
    void Day04SolvePart1_CalledWithRgbRepeated_Expect3() {
        // Arrange
        List<String> barcodes = List.of("rgbrgbrgbr");

        // Assert
        long expected = 3L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart1_CalledWithQuestionRv_Expect2() {
        // Arrange
        List<String> barcodes = List.of("?rv");

        // Assert
        long expected = 2L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart1_CalledWithOAndVAndY_Expect5() {
        // Arrange
        List<String> barcodes = List.of("o??v???y");

        // Assert
        long expected = 5L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart1_CalledWithBgAndV_Expect4() {
        // Arrange
        List<String> barcodes = List.of("??bg?v??");

        // Assert
        long expected = 4L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart1_CalledWithOnlyOneB_Expect1() {
        // Arrange
        List<String> barcodes = List.of("??b?????");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart1_CalledWithAllQuestionMarks_Expect1() {
        // Arrange
        List<String> barcodes = List.of("???");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day04.solvePart1(barcodes)).isEqualTo(expected);
    }

    @Test
    void Day04SolvePart2_CalledWithAlreadyJoinedBarcode_Expect16() {
        // Arrange
        List<String> lines = List.of("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r");

        // Assert
        long expected = 16L;

        // Act
        assertThat(Day04.solvePart2(lines)).isEqualTo(expected);
    }

    // endregion
}
