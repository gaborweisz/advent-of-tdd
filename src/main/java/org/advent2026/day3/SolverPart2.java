package org.advent2026.day3;

import util.FileReader;
import util.ListUtil;
import util.MatrixUtil;

import java.util.List;

public class SolverPart2 {
    
    

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2026_day3.txt");

        System.out.println("Solution for day 2026 / day 3 / b : " + new SolverPart2().solve(rows));
    }

    int solve(List<String> inputRows) {
        
        char[][] matrix = ListUtil.convertToCharArrayMatrix(inputRows);
        MatrixUtil.printMatrix(matrix);
        
        int squares = 0;

        squares = countStraightSquares(matrix, squares);

        return squares;
    }

    /**
     .#...
     ....#
     .....
     #....
     ...#.
     
     ..#..
     .....
     #...#
     .....
     ..#..
     */
    private static int countStraightSquares(char[][] matrix, int squares) {
        int len =  matrix.length;
        for (int i = 0; i < len - 1; i++) {
            for (int j = 0; j < len - 1; j++) {
                for (int n = 1; n < Math.min(len - j, len -i) ; n++) {
                    for(int tilt = 0; tilt < n; tilt++) {
                        if (j+tilt >= len || i + tilt >= len || i + n - tilt < 0 || j + n -tilt < 0) {
                            continue;
                        }
                        if (matrix[i][j+tilt] == '#' && matrix[i+tilt][j + n] == '#' && matrix[i + n - tilt][j] == '#' && matrix[i + n][j + n -tilt] == '#') {
                            System.out.println("Found a square with corners at: (" + i + ", " + (j+tilt) +  "), (" + (i+tilt) +  ", " + (j+n) + "), (" + (i+n-tilt) + ", " + j + "), (" + (i+n) + ", " + (j+n-tilt) + ")" + "; tilt : " + tilt + "; n : " + n + "; i = " + i + "; j = " + j );
                            squares++;
                        }
                    }
                }
            }
        }
        
        return squares;
    }


}
