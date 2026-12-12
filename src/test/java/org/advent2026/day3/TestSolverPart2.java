package org.advent2026.day3;

import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;

public class TestSolverPart2 {

    private void assertSquares(List<String> inputRows, int expected) {
        MatcherAssert.assertThat(new SolverPart2().solve(inputRows), equalTo(expected));
    }

    // ---- maps containing one square ----

    @Test
    void axisAlignedCornersSquare() {
        assertSquares(List.of(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
        ), 1);
    }

    @Test
    void tiltedSquare() {
        assertSquares(List.of(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#."
        ), 1);
    }

    @Test
    void diamondSquare() {
        assertSquares(List.of(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#.."
        ), 1);
    }

    @Test
    void largeTiltedSquare() {
        assertSquares(List.of(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#...."
        ), 1);
    }

    // ---- maps containing six squares (four small, one medium, one large) ----

    @Test
    void axisAlignedGridOfNinePoints() {
        assertSquares(List.of(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#"
        ), 6);
    }

    @Test
    void tiltedGridOfNinePoints() {
        assertSquares(List.of(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#.."
        ), 6);
    }

    // ---- irregular map ----

    @Test
    void irregularMapContainsFiveSquares() {
        assertSquares(List.of(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#"
        ), 5);
    }

    // ---- full map ----

    @Test
    void fullSevenBySevenMapContains196Squares() {
        assertSquares(List.of(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######"
        ), 196);
    }
}
