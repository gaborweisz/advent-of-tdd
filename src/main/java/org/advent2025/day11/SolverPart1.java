package org.advent2025.day11;

import util.FileReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolverPart1 {
    
    

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2025_day11.txt" );

        System.out.println("Solution for day 2025 / day 11/ a : " + new SolverPart1().solvePuzzle(rows));
    }

    long solvePuzzle(List<String> rows) {
        Map<String, Node> nodes = processInput(rows);
        
        Node you = nodes.get("you");
        countOutputs(you, nodes);
        
        return countOutputs(you, nodes);
    }
    
    int countOutputs(Node node, Map<String, Node> nodes) {
        if (node.links.get(0).equals("out")) {
            return 1;
        }
        
        int totalOutputs = 0;
        for (String linkId : node.links) {
            Node linkedNode = nodes.get(linkId);
            totalOutputs += countOutputs(linkedNode, nodes);
        }
        
        return totalOutputs;
    }
    
    Map<String, Node> processInput(List<String> rows) {
        Map<String, Node> nodes = new HashMap<>();
        
        for (String row : rows) {
            String[] parts = row.split(":");
            String id = parts[0].trim();
            String[] links = parts[1].trim().split(" ");
            Node node = new Node(id, List.of(links));
            nodes.put(id, node);
        }
        
        return nodes;
    }
    
}
