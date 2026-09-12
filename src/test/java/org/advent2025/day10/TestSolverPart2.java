package org.advent2025.day10;


import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;
import util.FileReader;

import java.util.List;

import static org.hamcrest.core.IsEqual.equalTo;

public class TestSolverPart2 {


    /**
     * [.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7}
     * [...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}
     * [.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}
     */

    @Test
    void test_solvePuzzle() {
        SolverPart2 solverPart2 = new SolverPart2();

        List<String> input = List.of(
                "[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7} " ,
                   "[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}" ,
                   "[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}"
        );

        MatcherAssert.assertThat(solverPart2.solvePuzzle(input), equalTo(33));
    }

    @Test
    void test_processInput() {
        SolverPart2 solverPart2 = new SolverPart2();

        List<String> input = List.of(
                "[.##.] (3) (1,3) (2) (2,3) (0,2) (0,1) {3,5,4,7} " ,
                   "[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}" ,
                   "[.###.#] (0,1,2,3,4) (0,3,4) (0,1,2,4,5) (1,2) {10,11,11,5,10,5}"
        );

        List<SolverPart2.Indicator> indicators = solverPart2.processInput(input);
        MatcherAssert.assertThat(indicators.size(), equalTo(3));

        SolverPart2.Indicator first = indicators.get(0);
        MatcherAssert.assertThat(first.buttonStrings.size(), equalTo(6));
        MatcherAssert.assertThat(first.buttonStrings, equalTo(List.of("(3)", "(1,3)", "(2)", "(2,3)", "(0,2)", "(0,1)")));

        MatcherAssert.assertThat(first.buttons.size(), equalTo(6));
        MatcherAssert.assertThat(first.buttons.get(0), equalTo(List.of(3)));
        MatcherAssert.assertThat(first.buttons.get(1), equalTo(List.of(1, 3)));
        MatcherAssert.assertThat(first.buttons.get(2), equalTo(List.of(2)));
        MatcherAssert.assertThat(first.buttons.get(3), equalTo(List.of(2, 3)));
        MatcherAssert.assertThat(first.buttons.get(4), equalTo(List.of(0, 2)));
        MatcherAssert.assertThat(first.buttons.get(5), equalTo(List.of(0, 1)));

        MatcherAssert.assertThat(first.joltageRequirements, equalTo(List.of("3", "5", "4", "7")));

        SolverPart2.Indicator second = indicators.get(1);
        MatcherAssert.assertThat(second.buttonStrings.size(), equalTo(5));
        MatcherAssert.assertThat(second.buttons.get(0), equalTo(List.of(0, 2, 3, 4)));
        MatcherAssert.assertThat(second.joltageRequirements, equalTo(List.of("7", "5", "12", "7", "2")));

        SolverPart2.Indicator third = indicators.get(2);
        MatcherAssert.assertThat(third.buttonStrings.size(), equalTo(4));
        MatcherAssert.assertThat(third.buttons.get(0), equalTo(List.of(0, 1, 2, 3, 4)));
        MatcherAssert.assertThat(third.joltageRequirements, equalTo(List.of("10", "11", "11", "5", "10", "5")));
    }

    /**
     * Regression test locking in the confirmed correct answer for the real puzzle input, so any
     * future change to minimumNumberOfButtonPresses/processInput that breaks it is caught.
     */
    @Test
    void test_solvePuzzle_withRealPuzzleInput() {
        SolverPart2 solverPart2 = new SolverPart2();
        FileReader fileReader = new FileReader();
        List<String> rows = fileReader.readFileAndConvertToStringArray("puzzleinput_2025_day10.txt");

        MatcherAssert.assertThat(solverPart2.solvePuzzle(rows), equalTo(15688));
    }
}
