package org.advent2025.day11;


import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;


import static org.hamcrest.core.IsEqual.equalTo;

public class TestSolverPart2 {


    

    @Test
    void test_solvePuzzle() {
        SolverPart2 solverPart2 = new SolverPart2();

        /**
         * Input 
         * svr: aaa bbb
         * aaa: fft
         * fft: ccc
         * bbb: tty
         * tty: ccc
         * ccc: ddd eee
         * ddd: hub
         * hub: fff
         * eee: dac
         * dac: fff
         * fff: ggg hhh
         * ggg: out
         * hhh: out
         */

        List<String> input = List.of(
                "svr: aaa bbb",
                "aaa: fft",
                "fft: ccc",
                "bbb: tty",
                "tty: ccc",
                "ccc: ddd eee",
                "ddd: hub",
                "hub: fff",
                "eee: dac",
                "dac: fff",
                "fff: ggg hhh",
                "ggg: out",
                "hhh: out"
        );

        MatcherAssert.assertThat(solverPart2.solvePuzzle(input), equalTo(2L));
    }
    
   
    
}
