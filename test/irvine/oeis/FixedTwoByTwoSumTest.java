package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for fixed 2 by 2 sum and high-stress rectangle counts.
 * @author Gregory Morse
 */
public class FixedTwoByTwoSumTest extends TestCase {

  private long literal(final int[] a, final int cols, final int limit, final int target, final boolean stress, final int at) {
    if (at == a.length) {
      for (int k = cols; k < a.length; ++k) {
        if (k % cols != 0) {
          final int diag = a[k] + a[k - cols - 1];
          final int anti = a[k - 1] + a[k - cols];
          if ((stress ? Math.abs(diag - anti) : diag + anti) != target) {
            return 0;
          }
        }
      }
      return 1;
    }
    long count = 0;
    for (int k = 0; k <= limit; ++k) {
      a[at] = k;
      count += literal(a, cols, limit, target, stress, at + 1);
    }
    return count;
  }

  public void testFixedSum() {
    for (int rows = 2; rows <= 3; ++rows) {
      for (int cols = 2; cols <= 3; ++cols) {
        for (int sum = 0; sum <= 3; ++sum) {
          assertEquals(Z.valueOf(literal(new int[rows * cols], cols, sum, sum, false, 0)),
            FixedTwoByTwoSum.count(rows, cols, sum));
        }
      }
    }
  }

  public void testHighStress() {
    for (int bound = 1; bound <= 3; ++bound) {
      for (int stress = bound + 1; stress <= 2 * bound + 1; ++stress) {
        final Z expected = Z.valueOf(literal(new int[6], 3, bound, stress, true, 0));
        assertEquals(expected, FixedTwoByTwoSum.highStress(2, 3, bound, stress));
        assertEquals(expected, FixedTwoByTwoSum.highStress(3, 2, bound, stress));
      }
    }
  }
}
