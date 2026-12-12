package org.advent2026.day2;

import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

public class TestSolverPart2 {
    

    /*
    So, the program rybryb could be rearranged into rrbbyy, giving a total distance of 32.
    The program vrvbvg could be rearranged into rvvvbg, a total distance of 33.
    The program groovyyoyo could be rearranged for a total distance of 55.
    The program roygbvroygbvroygbv could be rearranged for a total distance of 103.
     */
    @Test
    void test_solve_puzzle_a() {
        SolverPart2 solverPart2 = new SolverPart2();
        

        MatcherAssert.assertThat(solverPart2.solve("rybryb"), equalTo(32));
        MatcherAssert.assertThat(solverPart2.solve("vrvbvg"), equalTo(33));
        MatcherAssert.assertThat(solverPart2.solve("groovyyoyo"), equalTo(55));
        MatcherAssert.assertThat(solverPart2.solve("roygbvroygbvroygbv"), equalTo(103));
    }

}
