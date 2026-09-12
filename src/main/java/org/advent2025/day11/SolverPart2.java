package org.advent2025.day11;

import util.FileReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolverPart2 {

    Map<String, Node> nodes;
    // memo key: nodeId + "|" + seenFft + "|" + seenDac
    Map<String, Long> memo = new HashMap<>();

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2025_day11.txt");

        System.out.println("Solution for day 2025 / day 11/ b : " + new SolverPart2().solvePuzzle(rows));
    }

    long solvePuzzle(List<String> rows) {
        nodes = processInput(rows);

        Node start = nodes.get("svr");
        return countOutputs(start, false, false);
    }

    long countOutputs(Node node, boolean seenFft, boolean seenDac) {
        seenFft |= node.id.equals("fft");
        seenDac |= node.id.equals("dac");

        if (node.links.get(0).equals("out")) {
            return (seenFft && seenDac) ? 1L : 0L;
        }

        String key = node.id + "|" + seenFft + "|" + seenDac;
        Long cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        long total = 0;
        for (String linkId : node.links) {
            Node linkedNode = nodes.get(linkId);
            total += countOutputs(linkedNode, seenFft, seenDac);
        }

        memo.put(key, total);
        return total;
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