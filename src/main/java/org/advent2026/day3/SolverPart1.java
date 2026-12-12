package org.advent2026.day3;

import util.FileReader;
import util.ListUtil;
import util.MatrixUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SolverPart1 {
    
    

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2026_day3.txt");

        System.out.println("Solution for day 2026 / day 3 / a : " + new SolverPart1().solve(rows));
    }

    int solve(List<String> inputRows) {
        
        char[][] matrix = ListUtil.convertToCharArrayMatrix(inputRows);
        MatrixUtil.printMatrix(matrix);
        
        int squares = 0;
        
        for (int i = 0; i < matrix.length - 1; i++) {
            for (int j = 0; j < matrix[i].length - 1; j++) {
                if (matrix[i][j] == '#') {
                    System.out.println("Found a # at position: (" + i + ", " + j + ")");
                    for (int n = 1; n < Math.min(matrix[i].length - j, matrix.length -i) ; n++) {
                        if (matrix[i][j+n] == '#' && matrix[i+n][j] == '#' && matrix[i+n][j+n] == '#') {
                            squares++;
                        }
                    }
                }
            }
        }
        
        return squares;
    }
    
    
}
