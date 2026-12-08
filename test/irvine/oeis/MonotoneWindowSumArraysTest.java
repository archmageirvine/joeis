package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for monotone window sum arrays.
 * @author Gregory Morse
 */
public class MonotoneWindowSumArraysTest extends TestCase {

  private static boolean monotone(final int[] a, final int start, final int end, final int stride, final int step) {
    int previous = 0;
    for (int i = start; i + (step - 1) * stride < end; i += stride) {
      int sum = 0;
      for (int k = 0; k < step; ++k) {
        sum += a[i + k * stride];
      }
      if (sum < previous) {
        return false;
      }
      previous = sum;
    }
    return true;
  }

  private static long brute(final int[] a, final int columns, final int step, final int range, final int pos) {
    if (pos == a.length) {
      for (int row = 0; row < a.length; row += columns) {
        if (!monotone(a, row, row + columns, 1, step)) {
          return 0;
        }
      }
      for (int col = 0; col < columns; ++col) {
        if (!monotone(a, col, a.length, columns, step)) {
          return 0;
        }
      }
      return 1;
    }
    long count = 0;
    for (int k = 0; k <= range; ++k) {
      a[pos] = k;
      count += brute(a, columns, step, range, pos + 1);
    }
    return count;
  }

  public void testBruteForce() {
    for (int rows = 1; rows <= 5; ++rows) {
      for (int columns = 1; columns <= 9 / rows; ++columns) {
        for (int step = 1; step <= 4; ++step) {
          for (int range = 0; range <= 2; ++range) {
            assertEquals(Z.valueOf(brute(new int[rows * columns], columns, step, range, 0)),
              MonotoneWindowSumArrays.count(rows, columns, step, range));
          }
        }
      }
    }
  }
}
