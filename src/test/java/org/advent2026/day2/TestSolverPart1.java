package org.advent2026.day1;

import org.advent2026.day1.SolverPart1;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;

public class TestSolverPart1 {
    

    @Test
    void test_solve_puzzle_a() {
        org.advent2026.day1.SolverPart1 solverPart1 = new SolverPart1();
        List<String> input = List.of(
                "57",
                "57",
                "55",
                "57",
                "76",
                "78",
                "57",
                "45",
                "43",
                "78",
                "43",
                "76",
                "43",
                "78",
                "57",
                "45",
                "57",
                "76",
                "43",
                "43",
                "76");

        MatcherAssert.assertThat(solverPart1.mostCommonIds(input), equalTo(186276));
        MatcherAssert.assertThat(solverPart1.leastCommonIds(input), equalTo(193050));
    }

}
