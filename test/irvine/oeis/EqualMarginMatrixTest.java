package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Literal cell-assignment checks for matrices with equal margins.
 * @author Gregory Morse
 */
public class EqualMarginMatrixTest extends TestCase {

  private static long literal(final int bound, final int[] rows, final int[] columns, final int cell) {
    if (cell == rows.length * columns.length) {
      for (final int r : rows) {
        if (r != rows[0]) {
          return 0;
        }
      }
      for (final int c : columns) {
        if (c != columns[0]) {
          return 0;
        }
      }
      return 1;
    }
    final int r = cell / columns.length;
    final int c = cell % columns.length;
    long count = 0;
    for (int v = 0; v <= bound; ++v) {
      rows[r] += v;
      columns[c] += v;
      count += literal(bound, rows, columns, cell + 1);
      rows[r] -= v;
      columns[c] -= v;
    }
    return count;
  }

  public void testSmallMatrices() {
    for (int h = 1; h <= 3; ++h) {
      for (int w = 1; w <= 3; ++w) {
        for (int q = 0; q <= 2; ++q) {
          assertEquals(Z.valueOf(literal(q, new int[h], new int[w], 0)), EqualMarginMatrix.count(h, w, q));
        }
      }
    }
  }
}
