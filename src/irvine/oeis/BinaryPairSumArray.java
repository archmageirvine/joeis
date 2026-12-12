package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Componentwise ordered adjacent pair sums on binary rectangles.
 * @author Gregory Morse
 */
public final class BinaryPairSumArray {

  private final Map<Long, Z> mCache = new HashMap<>();

  private static int low(final int diagonal) {
    return Math.max(0, -diagonal);
  }

  private static int high(final int rows, final int columns, final int diagonal) {
    return Math.min(rows - 1, columns - 1 - diagonal);
  }

  /**
   * Count binary rectangles with nondecreasing horizontal sums down
   * each column and nondecreasing vertical sums across each row.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of ordered rectangles
   */
  public Z get(final int rows, final int columns) {
    final int h = Math.min(rows, columns);
    final int w = Math.max(rows, columns);
    if (h <= 1) {
      return Z.ONE.shiftLeft(w);
    }
    return mCache.computeIfAbsent(((long) h << Integer.SIZE) | w, k -> count(h, w));
  }

  private static Z count(final int rows, final int columns) {
    final int firstDiagonal = 1 - rows;
    final int lastDiagonal = columns - 1;
    int leftLow = low(firstDiagonal);
    int leftHigh = high(rows, columns, firstDiagonal) + 1;
    int centerLow = low(firstDiagonal + 1);
    int centerHigh = high(rows, columns, firstDiagonal + 1) + 1;
    Z[][] state = new Z[leftHigh - leftLow + 1][centerHigh - centerLow + 1];
    for (final Z[] row : state) {
      Arrays.fill(row, Z.ONE);
    }
    for (int d = firstDiagonal + 1; d < lastDiagonal; ++d) {
      final int rightLow = low(d + 1);
      final int rightHigh = high(rows, columns, d + 1) + 1;
      final Z[][] next = new Z[centerHigh - centerLow + 1][rightHigh - rightLow + 1];
      for (int l = leftLow; l <= leftHigh; ++l) {
        final Z[] counts = state[l - leftLow];
        for (int c = centerLow; c <= centerHigh; ++c) {
          final Z count = counts[c - centerLow];
          if (count != null) {
            // Along each diagonal, the entries are nondecreasing:
            // a block (u,v)/(x,y) requires y-u >= abs(x-v).
            // Hence x and v must agree except when the center rises.
            final int jump = c - 1;
            final int end = centerHigh - 2;
            int lastZero = Math.min(end, l - 2);
            int firstOne = Math.max(centerLow, l - 1);
            if (lastZero == jump) {
              --lastZero;
            }
            if (firstOne == jump) {
              ++firstOne;
            }
            final int lo = lastZero < centerLow ? rightLow : Math.max(rightLow, lastZero + 1);
            final int hi = firstOne > end ? rightHigh : Math.min(rightHigh, firstOne);
            final Z[] row = next[c - centerLow];
            for (int r = lo; r <= hi; ++r) {
              final int k = r - rightLow;
              row[k] = row[k] == null ? count : row[k].add(count);
            }
          }
        }
      }
      state = next;
      leftLow = centerLow;
      leftHigh = centerHigh;
      centerLow = rightLow;
      centerHigh = rightHigh;
    }
    Z total = Z.ZERO;
    for (final Z[] row : state) {
      for (final Z value : row) {
        if (value != null) {
          total = total.add(value);
        }
      }
    }
    return total;
  }
}
