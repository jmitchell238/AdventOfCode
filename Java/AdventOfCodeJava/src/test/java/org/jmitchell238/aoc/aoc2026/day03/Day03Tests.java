package org.jmitchell238.aoc.aoc2026.day03;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class Day03Tests {

    private static final String TEST_DIR = "src/test/java/org/jmitchell238/aoc/aoc2026/day03/";
    private static final String REAL_INPUT = "src/main/java/org/jmitchell238/aoc/aoc2026/day03/input.txt";

    @Test
    void Day03Part1_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day03Part1Input = TEST_DIR + "input_test_part1.txt";

        // Assert
        long expected = 5L;

        // Act
        assertThat(Day03.part1(day03Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day03Part1_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day03Part1Input = REAL_INPUT;

        // Assert
        long expected = 347L;

        // Act
        assertThat(Day03.part1(day03Part1Input)).isEqualTo(expected);
    }

    @Test
    void Day03Part2_CalledWithTestInput_ExpectCorrectAnswer() {
        // Arrange
        String day03Part2Input = TEST_DIR + "input_test_part2.txt";

        // Assert
        long expected = 6L;

        // Act
        assertThat(Day03.part2(day03Part2Input)).isEqualTo(expected);
    }

    @Test
    void Day03Part2_CalledWithRealInput_ExpectCorrectAnswer() {
        // Arrange
        String day03Part2Input = REAL_INPUT;

        // Assert
        long expected = 1579L;

        // Act
        assertThat(Day03.part2(day03Part2Input)).isEqualTo(expected);
    }

    // region : Unit tests on the solve methods (no files needed)

    @Test
    void Day03SolvePart1_CalledWithCornersOnly_Expect1() {
        // Arrange
        List<String> data = List.of(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithSmallSquareInMiddle_Expect1() {
        // Arrange
        List<String> data = List.of(
                ".....",
                ".....",
                ".##..",
                ".##..",
                ".....");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithBusyMapWithOneSquare_Expect1() {
        // Arrange
        List<String> data = List.of(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithTwoNestedSquares_Expect2() {
        // Arrange
        List<String> data = List.of(
                "#..#",
                ".##.",
                ".##.",
                "#..#");

        // Assert
        long expected = 2L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithTwoOverlappingSquares_Expect2() {
        // Arrange
        List<String> data = List.of(
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#");

        // Assert
        long expected = 2L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithThreeByThreeTrees_Expect5() {
        // Arrange
        List<String> data = List.of(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#");

        // Assert
        long expected = 5L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart1_CalledWithAllTrees_Expect30() {
        // Arrange
        List<String> data = List.of(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####");

        // Assert
        long expected = 30L;

        // Act
        assertThat(Day03.solvePart1(Grid.from(data))).isEqualTo(expected);
    }


    @Test
    void Day03SolvePart2_CalledWithAlignedCornersOnly_Expect1() {
        // Arrange
        List<String> data = List.of(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithSlightlyTiltedSquare_Expect1() {
        // Arrange
        List<String> data = List.of(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#.");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithDiamondSquare_Expect1() {
        // Arrange
        List<String> data = List.of(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#..");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithTiltedSquareSevenWide_Expect1() {
        // Arrange
        List<String> data = List.of(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#....");

        // Assert
        long expected = 1L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithNineAlignedTrees_Expect6() {
        // Arrange
        List<String> data = List.of(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#");

        // Assert
        long expected = 6L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithNineTiltedTrees_Expect6() {
        // Arrange
        List<String> data = List.of(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#..");

        // Assert
        long expected = 6L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithBusyMap_Expect5() {
        // Arrange
        List<String> data = List.of(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#");

        // Assert
        long expected = 5L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    @Test
    void Day03SolvePart2_CalledWithAllTreesSevenBySeven_Expect196() {
        // Arrange
        List<String> data = List.of(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######");

        // Assert
        long expected = 196L;

        // Act
        assertThat(Day03.solvePart2(Grid.from(data))).isEqualTo(expected);
    }

    // endregion
}
