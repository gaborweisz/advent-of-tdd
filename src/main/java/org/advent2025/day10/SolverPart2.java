package org.advent2025.day10;

import util.FileReader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SolverPart2 {

    static class Indicator {

        List<List<Integer>> buttons = new ArrayList<>();
        List<String> buttonStrings = new ArrayList<>();
        List<String> joltageRequirements = new ArrayList<>();
    }

    public static void main(String[] args) {
        var f = new FileReader();
        List<String> rows = f.readFileAndConvertToStringArray("puzzleinput_2025_day10.txt");

        System.out.println("Solution for day 2025 / day 10/ b : " + new SolverPart2().solvePuzzle(rows));
    }

    int solvePuzzle(List<String> rows) {
        List<Indicator> indicators = processInput(rows);
        int totalButtonPresses = 0;

        for (Indicator indicator : indicators) {
            totalButtonPresses += minimumNumberOfButtonPresses(indicator);
        }

        return totalButtonPresses;
    }

    /**
     * Finds the minimum total number of button presses needed so that, for every counter,
     * the sum of presses of the buttons affecting it exactly equals the required joltage value.
     *
     * This is a linear system A*x = b, x >= 0 integer, minimizing sum(x). We reduce A to reduced
     * row-echelon form using EXACT rational arithmetic (no floating point error), which expresses
     * every "pivot" button's press count as an affine function of the remaining "free" buttons.
     * The number of free buttons (nullspace dimension) is typically very small, so we then do a
     * bounded depth-first search over just those free variables - validating each row's
     * integer/non-negativity constraint as soon as all its free-variable dependencies are known,
     * pruning infeasible branches early without ever excluding a valid optimal solution.
     */
    int minimumNumberOfButtonPresses(Indicator indicator) {
        int[] target = parseTargets(indicator);
        long sumTarget = sumOf(target);
        if (sumTarget == 0) {
            return 0;
        }

        int numButtons = indicator.buttons.size();
        Frac[][] augmented = buildAugmentedMatrix(indicator, target, numButtons);
        List<Integer> pivotCols = reduceToRref(augmented, target.length, numButtons);
        List<Integer> freeCols = computeFreeColumns(numButtons, pivotCols);
        List<PivotRow> pivotRows = buildPivotRows(augmented, pivotCols, freeCols, numButtons);

        List<List<Integer>> rowsByLastFreeVar = new ArrayList<>();
        for (int p = 0; p < freeCols.size(); p++) {
            rowsByLastFreeVar.add(new ArrayList<>());
        }
        long fixedSum = groupPivotRowsByLastFreeVariable(pivotRows, rowsByLastFreeVar);

        long[] best = {sumTarget + 1};
        long[] freeVarValues = new long[freeCols.size()];
        searchFreeVariables(0, freeVarValues, pivotRows, rowsByLastFreeVar, sumTarget, fixedSum, 0, 0, best);
        return (int) best[0];
    }

    private int[] parseTargets(Indicator indicator) {
        int[] target = new int[indicator.joltageRequirements.size()];
        for (int i = 0; i < target.length; i++) {
            target[i] = Integer.parseInt(indicator.joltageRequirements.get(i));
        }
        return target;
    }

    private long sumOf(int[] values) {
        long total = 0;
        for (int v : values) {
            total += v;
        }
        return total;
    }

    /** Builds the [counters x (buttons+1)] augmented matrix "A | b" for A*x = b. */
    private Frac[][] buildAugmentedMatrix(Indicator indicator, int[] target, int numButtons) {
        int numCounters = target.length;
        Frac[][] m = new Frac[numCounters][numButtons + 1];
        for (int r = 0; r < numCounters; r++) {
            for (int c = 0; c <= numButtons; c++) {
                m[r][c] = Frac.ZERO;
            }
            m[r][numButtons] = Frac.of(target[r]);
        }
        for (int j = 0; j < numButtons; j++) {
            for (int c : indicator.buttons.get(j)) {
                m[c][j] = Frac.ONE;
            }
        }
        return m;
    }

    /**
     * Gauss-Jordan elimination to reduced row-echelon form (mutates {@code m} in place).
     * Returns the pivot column chosen for each row, in row order.
     */
    private List<Integer> reduceToRref(Frac[][] m, int numCounters, int numButtons) {
        List<Integer> pivotCols = new ArrayList<>();
        int rowPtr = 0;
        for (int col = 0; col < numButtons && rowPtr < numCounters; col++) {
            int sel = findNonZeroRowFrom(m, col, rowPtr, numCounters);
            if (sel == -1) {
                continue;
            }
            swapRows(m, rowPtr, sel);
            normalizePivotRow(m, rowPtr, col, numButtons);
            eliminateColumnFromOtherRows(m, rowPtr, col, numCounters, numButtons);
            pivotCols.add(col);
            rowPtr++;
        }
        return pivotCols;
    }

    private int findNonZeroRowFrom(Frac[][] m, int col, int fromRow, int numCounters) {
        for (int row = fromRow; row < numCounters; row++) {
            if (m[row][col].isNonZero()) {
                return row;
            }
        }
        return -1;
    }

    private void swapRows(Frac[][] m, int rowA, int rowB) {
        Frac[] tmp = m[rowA];
        m[rowA] = m[rowB];
        m[rowB] = tmp;
    }

    private void normalizePivotRow(Frac[][] m, int pivotRow, int col, int numButtons) {
        Frac pivotVal = m[pivotRow][col];
        for (int c = col; c <= numButtons; c++) {
            m[pivotRow][c] = m[pivotRow][c].div(pivotVal);
        }
    }

    private void eliminateColumnFromOtherRows(Frac[][] m, int pivotRow, int col, int numCounters, int numButtons) {
        for (int row = 0; row < numCounters; row++) {
            if (row == pivotRow) {
                continue;
            }
            Frac factor = m[row][col];
            if (factor.isNonZero()) {
                for (int c = col; c <= numButtons; c++) {
                    m[row][c] = m[row][c].sub(factor.mul(m[pivotRow][c]));
                }
            }
        }
    }

    private List<Integer> computeFreeColumns(int numButtons, List<Integer> pivotCols) {
        boolean[] isPivotCol = new boolean[numButtons];
        for (int pc : pivotCols) {
            isPivotCol[pc] = true;
        }
        List<Integer> freeCols = new ArrayList<>();
        for (int c = 0; c < numButtons; c++) {
            if (!isPivotCol[c]) {
                freeCols.add(c);
            }
        }
        return freeCols;
    }

    private List<PivotRow> buildPivotRows(Frac[][] m, List<Integer> pivotCols, List<Integer> freeCols, int numButtons) {
        List<PivotRow> rows = new ArrayList<>();
        for (int i = 0; i < pivotCols.size(); i++) {
            Frac[] coeffs = new Frac[freeCols.size()];
            for (int fp = 0; fp < freeCols.size(); fp++) {
                coeffs[fp] = m[i][freeCols.get(fp)];
            }
            rows.add(new PivotRow(m[i][numButtons], coeffs));
        }
        return rows;
    }

    /**
     * A row from the reduced system: x[pivotColumn] = constant - sum(freeCoeff[p] * freeVar[p]).
     */
    private record PivotRow(Frac constant, Frac[] freeCoeff) {

        /** Highest free-variable position this row depends on, or -1 if it's a plain constant. */
        int lastDependentFreeVarPosition() {
            int maxPos = -1;
            for (int p = 0; p < freeCoeff.length; p++) {
                if (freeCoeff[p].isNonZero()) {
                    maxPos = p;
                }
            }
            return maxPos;
        }

        /** Evaluates this row's pivot-variable value using only free-variable assignments t[0..uptoPos]. */
        Frac evaluate(long[] t, int uptoPos) {
            Frac value = constant;
            for (int p = 0; p <= uptoPos; p++) {
                if (freeCoeff[p].isNonZero()) {
                    value = value.sub(freeCoeff[p].mul(Frac.of(t[p])));
                }
            }
            return value;
        }
    }

    /**
     * Splits pivot rows into buckets keyed by the last free variable they depend on, so during the
     * search a row can be validated as soon as that free variable is assigned. Rows that don't
     * depend on any free variable are constants - their (already known) values are summed and
     * returned as the fixed contribution to the total press count.
     */
    private long groupPivotRowsByLastFreeVariable(List<PivotRow> pivotRows, List<List<Integer>> rowsByLastFreeVarOut) {
        long fixedSum = 0;
        for (int i = 0; i < pivotRows.size(); i++) {
            PivotRow row = pivotRows.get(i);
            int lastPos = row.lastDependentFreeVarPosition();
            if (lastPos == -1) {
                fixedSum += requireNonNegativeInteger(row.constant());
            } else {
                rowsByLastFreeVarOut.get(lastPos).add(i);
            }
        }
        return fixedSum;
    }

    private long requireNonNegativeInteger(Frac value) {
        if (value.isFraction() || value.signum() < 0) {
            throw new IllegalStateException("Puzzle input has no valid non-negative integer solution");
        }
        return value.toLongExact();
    }

    /**
     * Depth-first search over the free variables (one per recursion level). At each level we
     * compute a valid [lo, hi] range for that variable from every pivot row that now becomes fully
     * determined, try each candidate value, and only recurse into values for which every such row
     * evaluates to a non-negative integer.
     */
    private void searchFreeVariables(int pos, long[] freeVarValues, List<PivotRow> pivotRows,
                                      List<List<Integer>> rowsByLastFreeVar, long sumTarget, long fixedSum,
                                      long freeVarSum, long determinedRowSum, long[] best) {
        long partialTotal = fixedSum + freeVarSum + determinedRowSum;
        if (partialTotal >= best[0]) {
            return;
        }
        if (pos == rowsByLastFreeVar.size()) {
            best[0] = partialTotal;
            return;
        }

        List<Integer> rowsAtThisPos = rowsByLastFreeVar.get(pos);
        Bounds bounds = computeBounds(pos, freeVarValues, pivotRows, rowsAtThisPos, sumTarget);

        for (long value = bounds.lo(); value <= bounds.hi(); value++) {
            freeVarValues[pos] = value;
            Long rowSumAtThisPos = evaluateRowsIfValid(pos, freeVarValues, pivotRows, rowsAtThisPos);
            if (rowSumAtThisPos == null) {
                continue;
            }
            searchFreeVariables(pos + 1, freeVarValues, pivotRows, rowsByLastFreeVar, sumTarget, fixedSum,
                    freeVarSum + value, determinedRowSum + rowSumAtThisPos, best);
        }
    }

    private record Bounds(long lo, long hi) {
    }

    /**
     * Computes the valid [lo, hi] range for the free variable at {@code pos}, using only the rows
     * that become fully determined once it's assigned (i.e. rows whose last dependency is exactly
     * this position). Each such row's non-negativity requirement (constant - contributions <= or >=
     * a multiple of this variable) translates directly into an upper or lower bound.
     */
    private Bounds computeBounds(int pos, long[] freeVarValues, List<PivotRow> pivotRows,
                                  List<Integer> rowsAtThisPos, long sumTarget) {
        long lo = 0;
        long hi = sumTarget;
        for (int rowIdx : rowsAtThisPos) {
            PivotRow row = pivotRows.get(rowIdx);
            Frac coeffAtPos = row.freeCoeff()[pos];
            Frac contributionsBeforeThisPos = row.evaluate(freeVarValues, pos - 1);
            Frac bound = contributionsBeforeThisPos.div(coeffAtPos);
            if (coeffAtPos.signum() > 0) {
                hi = Math.min(hi, clamp(bound.floor(), sumTarget));
            } else {
                lo = Math.max(lo, clamp(bound.ceil(), sumTarget));
            }
        }
        return new Bounds(lo, hi);
    }

    /**
     * Evaluates every row that's now fully determined (depends only on free variables assigned up
     * to {@code pos}); returns their summed value, or {@code null} if any of them is not a
     * non-negative integer (making this branch infeasible).
     */
    private Long evaluateRowsIfValid(int pos, long[] freeVarValues, List<PivotRow> pivotRows, List<Integer> rowsAtThisPos) {
        long total = 0;
        for (int rowIdx : rowsAtThisPos) {
            Frac value = pivotRows.get(rowIdx).evaluate(freeVarValues, pos);
            if (value.isFraction() || value.signum() < 0) {
                return null;
            }
            total += value.toLongExact();
        }
        return total;
    }

    /**
     * Clamps a BigInteger bound into the [0, hi] range and converts it to a long, without
     * overflow risk (BigInteger values from Frac arithmetic can be arbitrarily large/small,
     * but a valid bound for a press count is always within [0, sumTarget]).
     */
    private long clamp(java.math.BigInteger v, long hi) {
        if (v.signum() < 0) {
            return 0;
        }
        java.math.BigInteger hiB = java.math.BigInteger.valueOf(hi);
        if (v.compareTo(hiB) > 0) {
            return hi;
        }
        return v.longValueExact();
    }

    /**
     * Exact fraction arithmetic (BigInteger numerator/denominator) so that the row-reduction and
     * feasibility checks above never suffer floating point rounding error.
     */
    private static final class Frac {
        static final Frac ZERO = new Frac(java.math.BigInteger.ZERO, java.math.BigInteger.ONE);
        static final Frac ONE = new Frac(java.math.BigInteger.ONE, java.math.BigInteger.ONE);

        final java.math.BigInteger num;
        final java.math.BigInteger den;

        Frac(java.math.BigInteger n, java.math.BigInteger d) {
            if (d.signum() < 0) {
                n = n.negate();
                d = d.negate();
            }
            java.math.BigInteger g = n.gcd(d);
            if (g.signum() != 0 && !g.equals(java.math.BigInteger.ONE)) {
                n = n.divide(g);
                d = d.divide(g);
            }
            num = n;
            den = d;
        }

        static Frac of(long v) {
            return new Frac(java.math.BigInteger.valueOf(v), java.math.BigInteger.ONE);
        }


        Frac sub(Frac o) {
            return new Frac(num.multiply(o.den).subtract(o.num.multiply(den)), den.multiply(o.den));
        }

        Frac mul(Frac o) {
            return new Frac(num.multiply(o.num), den.multiply(o.den));
        }

        Frac div(Frac o) {
            return new Frac(num.multiply(o.den), den.multiply(o.num));
        }

        boolean isNonZero() {
            return num.signum() != 0;
        }

        int signum() {
            return num.signum();
        }


        boolean isFraction() {
            return !den.equals(java.math.BigInteger.ONE);
        }

        long toLongExact() {
            return num.longValueExact();
        }

        java.math.BigInteger floor() {
            java.math.BigInteger[] qr = num.divideAndRemainder(den);
            if (qr[1].signum() < 0) {
                return qr[0].subtract(java.math.BigInteger.ONE);
            }
            return qr[0];
        }

        java.math.BigInteger ceil() {
            java.math.BigInteger[] qr = num.divideAndRemainder(den);
            if (qr[1].signum() > 0) {
                return qr[0].add(java.math.BigInteger.ONE);
            }
            return qr[0];
        }
    }

   
    List<Indicator> processInput(List<String> rows) {
        List<Indicator> indicators = new ArrayList<>();
        for (String row : rows) {
            Indicator indicator = new Indicator();
            indicators.add(indicator);
            String[] parts = row.split(" ");

            // parts[0] is the lights section, e.g. "[##.#..]" -> ignored
            // last part is the joltage section, e.g. "{3,5,4,7}"
            // everything in between are button groups, e.g. "(3)" "(1,3)" ...
            for (int i = 1; i < parts.length - 1; i++) {
                String buttonPart = parts[i];
                indicator.buttonStrings.add(buttonPart);
                String stripped = buttonPart.substring(1, buttonPart.length() - 1);
                List<Integer> button = new ArrayList<>();
                for (String index : stripped.split(",")) {
                    button.add(Integer.parseInt(index));
                }
                indicator.buttons.add(button);
            }

            String joltagePart = parts[parts.length - 1];
            String strippedJoltage = joltagePart.substring(1, joltagePart.length() - 1);
            Collections.addAll(indicator.joltageRequirements, strippedJoltage.split(","));
        }

        return indicators;
    }

   

}
