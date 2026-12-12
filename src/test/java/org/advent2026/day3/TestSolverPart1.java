package org.advent2026.day3;

import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;

public class TestSolverPart1 {

    private void assertSquares(List<String> inputRows, int expected) {
        MatcherAssert.assertThat(new SolverPart1().solve(inputRows), equalTo(expected));
    }

    // ---- maps containing one square ----

    @Test
    void test_one_square_corners_of_5x5() {
        assertSquares(List.of(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"), 1);
    }

    @Test
    void test_one_square_in_non_square_map() {
        assertSquares(List.of(
                ".#..#",
                ".....",
                ".....",
                ".#..#"), 1);
    }

    @Test
    void test_one_square_smallest_size() {
        assertSquares(List.of(
                ".....",
                ".....",
                ".....",
                ".##..",
                ".##..",
                "....."), 1);
    }

    @Test
    void test_one_square_among_noise() {
        assertSquares(List.of(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#"), 1);
    }

    // ---- maps containing two squares ----

    @Test
    void test_two_squares_nested() {
        assertSquares(List.of(
                "#..#",
                ".##.",
                ".##.",
                "#..#"), 2);
    }

    @Test
    void test_two_squares_sharing_a_corner() {
        assertSquares(List.of(
                "#...#",
                ".....",
                "..#.#",
                ".....",
                "#.#.#"), 2);
    }

    @Test
    void test_two_squares_overlapping() {
        assertSquares(List.of(
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#"), 2);
    }

    @Test
    void test_two_small_squares() {
        assertSquares(List.of(
                ".##..",
                ".##.#",
                ".....",
                "#.##.",
                "..##."), 2);
    }

    // ---- larger examples ----

    @Test
    void test_five_squares_four_small_one_large() {
        assertSquares(List.of(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#"), 5);
    }

    @Test
    void test_thirty_squares_full_map() {
        assertSquares(List.of(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####"), 30);
    }
}
