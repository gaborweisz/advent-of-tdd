package org.advent2025.day11;


import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.hamcrest.core.IsEqual.equalTo;

public class TestSolverPart1 {


    

    @Test
    void test_solvePuzzle() {
        SolverPart1 solverPart1 = new SolverPart1();

        /**
         * Input 
         * aaa: you hhh
         * you: bbb ccc
         * bbb: ddd eee
         * ccc: ddd eee fff
         * ddd: ggg
         * eee: out
         * fff: out
         * ggg: out
         * hhh: ccc fff iii
         * iii: out
         */

        List<String> input = List.of(
                "aaa: you hhh",
                "you: bbb ccc",
                "bbb: ddd eee",
                "ccc: ddd eee fff",
                "ddd: ggg",
                "eee: out",
                "fff: out",
                "ggg: out",
                "hhh: ccc fff iii",
                "iii: out"
        );

        MatcherAssert.assertThat(solverPart1.solvePuzzle(input), equalTo(5L));
    }
    
    @Test
    void test_processInput() {

        SolverPart1 solverPart1 = new SolverPart1();

        List<String> input = List.of(
                "aaa: you hhh",
                "you: bbb ccc",
                "bbb: ddd eee",
                "ccc: ddd eee fff",
                "ddd: ggg",
                "eee: out",
                "fff: out",
                "ggg: out",
                "hhh: ccc fff iii",
                "iii: out"
        );
        
        
        Map<String, Node> nodes = solverPart1.processInput(input);

        MatcherAssert.assertThat(nodes.size(), equalTo(10));
        MatcherAssert.assertThat(nodes.get("aaa").links.size(), equalTo(2));
        MatcherAssert.assertThat(nodes.get("you").links.size(), equalTo(2));
        MatcherAssert.assertThat(nodes.get("bbb").links.size(), equalTo(2));
        MatcherAssert.assertThat(nodes.get("ccc").links.size(), equalTo(3));
        MatcherAssert.assertThat(nodes.get("ddd").links.size(), equalTo(1));
        MatcherAssert.assertThat(nodes.get("eee").links.size(), equalTo(1));
        MatcherAssert.assertThat(nodes.get("fff").links.size(), equalTo(1));
        MatcherAssert.assertThat(nodes.get("ggg").links.size(), equalTo(1));
        MatcherAssert.assertThat(nodes.get("hhh").links.size(), equalTo(3));
        MatcherAssert.assertThat(nodes.get("iii").links.size(), equalTo(1));    
        
        MatcherAssert.assertThat(nodes.get("aaa").links.get(0), equalTo("you"));
        MatcherAssert.assertThat(nodes.get("aaa").links.get(1), equalTo("hhh"));
        MatcherAssert.assertThat(nodes.get("you").links.get(0), equalTo("bbb"));
        MatcherAssert.assertThat(nodes.get("you").links.get(1), equalTo("ccc"));
        MatcherAssert.assertThat(nodes.get("bbb").links.get(0), equalTo("ddd"));
        MatcherAssert.assertThat(nodes.get("bbb").links.get(1), equalTo("eee"));
        MatcherAssert.assertThat(nodes.get("ccc").links.get(0), equalTo("ddd"));
        MatcherAssert.assertThat(nodes.get("ccc").links.get(1), equalTo("eee"));
        MatcherAssert.assertThat(nodes.get("ccc").links.get(2), equalTo("fff"));
        MatcherAssert.assertThat(nodes.get("ddd").links.get(0), equalTo("ggg"));
        MatcherAssert.assertThat(nodes.get("eee").links.get(0), equalTo("out"));
        MatcherAssert.assertThat(nodes.get("fff").links.get(0), equalTo("out"));
        MatcherAssert.assertThat(nodes.get("ggg").links.get(0), equalTo("out"));
        MatcherAssert.assertThat(nodes.get("hhh").links.get(0), equalTo("ccc"));
        MatcherAssert.assertThat(nodes.get("hhh").links.get(1), equalTo("fff"));
        MatcherAssert.assertThat(nodes.get("hhh").links.get(2), equalTo("iii"));
        MatcherAssert.assertThat(nodes.get("iii").links.get(0), equalTo("out"));        
        
    }
    
    
}
