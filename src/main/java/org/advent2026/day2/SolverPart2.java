package org.advent2026.day2;

import util.FileReader;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SolverPart2 {
    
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

        System.out.println("Solution for day 2026 / day 2 / b : " + new SolverPart2().solve(rows.get(0)));
    }

    int solve(String instructions) {
        int sumDistance = 0;
        System.out.println("Instructions: " + instructions);
        
        Map<Character, Integer> countMap = count(instructions);
        char prevKey = 'r';
        
        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            char key = entry.getKey();
            int count = entry.getValue();
           
            if (count == 0) continue;
            int distance = distanceMap.get(key) > distanceMap.get(prevKey) ? distanceMap.get(key) - distanceMap.get(prevKey) : distanceMap.get(key) - distanceMap.get(prevKey)  + 6  ;
            sumDistance += 6 * (count - 1) + distance ;
            
            System.out.println("Color: " + key + ", Count: " + count + ", Prevkey : " + prevKey + " Key: " + key + " Distance: " + distance);
            prevKey = key;
        }
        
        System.out.println("Sum Distance: " + sumDistance);
        
        return sumDistance;
    }
    
    
    Map<Character, Integer> count(String instructions) {
        Map<java.lang.Character, java.lang.Integer> countMap = new LinkedHashMap<>() {{
            put('r', 0);
            put('v', 0);
            put('b', 0);
            put('g', 0);
            put('y', 0);
            put('o', 0);
            
        }};
        
        for (Character c : instructions.toCharArray()) {
            countMap.compute(c, (k, v) -> v == null ? 1 : v + 1);
        }
        
        return countMap;
    }


}
