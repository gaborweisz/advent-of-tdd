package org.advent2026.day1;

import util.FileReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolverPart1 {
    
    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2026_day1.txt");

        System.out.println("Solution for day 2026 / day 1 / a : " + new SolverPart1().mostCommonIds(rows));
        System.out.println("Solution for day 2026 / day 1 / b: " + new SolverPart1().leastCommonIds(rows));
    }

    int mostCommonIds(List<String> numbers) {
        Map<String, Integer> numCount = new HashMap<>() ;
        for (String n: numbers) 
            numCount.compute(n, (k, v) -> v == null ? 1 : v + 1);
        return numCount.entrySet().stream().sorted((Map.Entry.<String, Integer>comparingByValue().reversed())) .limit(3).map(e -> Integer.parseInt(e.getKey())).reduce(1, (a, b) -> a * b); 
    }

    int leastCommonIds(List<String> numbers) {
        Map<String, Integer> numCount = new HashMap<>() ;
        for (String n: numbers) 
            numCount.compute(n, (k, v) -> v == null ? 1 : v + 1);
        return numCount.entrySet().stream().sorted((Map.Entry.<String, Integer>comparingByValue())) .limit(3).map(e -> Integer.parseInt(e.getKey())).reduce(1, (a, b) -> a * b);
    }
}
