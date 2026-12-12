package org.advent2026.day2;

import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;

public class TestSolverPart1 {
    

    /*
    A robot with program roygbv would travel a total distance of 11.
    A robot with program vbgyor would travel a total distance of 30.
    A robot with program vvvvvv would travel a total distance of 35.
     */
    @Test
    void test_solve_puzzle_a() {
        SolverPart1 solverPart1 = new SolverPart1();
        

        MatcherAssert.assertThat(solverPart1.solve("roygbv"), equalTo(11));
        MatcherAssert.assertThat(solverPart1.solve("vbgyor"), equalTo(30));
        MatcherAssert.assertThat(solverPart1.solve("vvvvvv"), equalTo(35));
    }

}
