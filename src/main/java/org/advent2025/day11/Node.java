package org.advent2025.day11;

import java.util.List;

public class Node {
    
    String id;
    List<String> links;

    public Node(String id, List<String> links) {
        this.id = id;
        this.links = links;
    }
}
