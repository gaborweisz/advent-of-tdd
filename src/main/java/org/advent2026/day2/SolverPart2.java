package org.advent2026.day2;

import util.FileReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolverPart1 {
    
    Map<Character, Integer> distanceMap = new HashMap<>() {{
        put('r', 1);
        put('o', 2);
        put('y', 3);
        put('g', 4);
        put('b', 5);
        put('v', 6);
    }};

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2026_day2.txt");

        System.out.println("Solution for day 2026 / day 2 / a : " + new SolverPart1().solve(rows.get(0)));
    }

    int solve(String instructions) {
        int sumDistance = 0;
        char currentPos = 'r';
        for (char i : instructions.toCharArray()) {
            int curr = distanceMap.get(currentPos);
            int next = distanceMap.get(i);
            
            currentPos = i;
            sumDistance += next > curr ? next - curr : next - curr + 6;
        }
        return sumDistance;
    }


}
