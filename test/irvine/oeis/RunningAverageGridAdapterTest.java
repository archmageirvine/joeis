package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.RunningAverageGrid.Condition;
import irvine.oeis.triangle.ArraySelector;
import junit.framework.TestCase;

/**
 * Check each running-average condition by independent exhaustive enumeration.
 * @author Gregory Morse
 */
public class RunningAverageGridAdapterTest extends TestCase {

  private boolean line(final int[][] matrix, int i, int j, final int dr, final int dc) {
    int total = 0;
    int count = 0;
    while (i < matrix.length && j < matrix[0].length) {
      final int x = matrix[i][j];
      if (count * x < total) {
        return false;
      }
      total += x;
      ++count;
      i += dr;
      j += dc;
    }
    return true;
  }

  private void update(final int[][] matrix, final int max, final long[] counts) {
    for (int i = 0; i < matrix.length; ++i) {
      if (!line(matrix, i, 0, 0, 1)) {
        return;
      }
    }
    for (int j = 0; j < matrix[0].length; ++j) {
      if (!line(matrix, 0, j, 1, 0)) {
        return;
      }
    }
    boolean diagonal = true;
    for (int i = 0; i < matrix.length; ++i) {
      diagonal &= line(matrix, i, 0, 1, 1);
    }
    for (int j = 1; j < matrix[0].length; ++j) {
      diagonal &= line(matrix, 0, j, 1, 1);
    }
    final int[] digits = new int[max + 1];
    for (final int[] row : matrix) {
      for (final int x : row) {
        ++digits[x];
      }
    }
    int lo = Integer.MAX_VALUE;
    int hi = 0;
    for (final int n : digits) {
      lo = Math.min(lo, n);
      hi = Math.max(hi, n);
    }
    ++counts[Condition.NONE.ordinal()];
    ++counts[(diagonal ? Condition.DIAGONALS : Condition.DECREASING_DIAGONAL).ordinal()];
    if (hi - lo <= 1) {
      ++counts[Condition.BALANCED.ordinal()];
    }
  }

  private void fill(final int[][] matrix, final int max, final int at, final long[] counts) {
    final int width = matrix[0].length;
    if (at == width * matrix.length) {
      update(matrix, max, counts);
      return;
    }
    for (int x = 0; x <= max; ++x) {
      matrix[at / width][at % width] = x;
      fill(matrix, max, at + 1, counts);
    }
  }

  public void testCursors() {
    final RunningAverageGrid rows = new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS);
    for (final Z count : new Z[] {Z.THREE, Z.valueOf(6), Z.valueOf(6), Z.valueOf(11), Z.valueOf(20), Z.valueOf(11)}) {
      assertEquals(count, rows.next());
    }
    final Sequence column = new ArraySelector(1, new RunningAverageGrid(1, 1, 1, 3, Condition.DIAGONALS),
      1, n -> new int[] {n, 2});
    assertEquals(Z.valueOf(6), column.next());
    assertEquals(Z.valueOf(20), column.next());
  }

  public void testRectangles() {
    for (int max = 1; max <= 3; ++max) {
      final RunningAverageGrid[] generators = new RunningAverageGrid[Condition.values().length];
      for (final Condition mode : Condition.values()) {
        generators[mode.ordinal()] = new RunningAverageGrid(1, 1, 1, max + 1, mode);
      }
      for (int i = 1; i <= 3; ++i) {
        for (int j = 1; j <= 3; ++j) {
          final long[] counts = new long[generators.length];
          fill(new int[i][j], max, 0, counts);
          for (int k = 0; k < generators.length; ++k) {
            assertEquals(Z.valueOf(counts[k]), generators[k].matrixElement(i, j));
            assertEquals(Z.valueOf(counts[k]), generators[k].matrixElement(j, i));
          }
        }
      }
    }
  }
}
