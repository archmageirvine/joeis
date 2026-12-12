package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the power-series recurrence against direct ordered-child convolution.
 * @author Gregory Morse
 */
public class OrderedThinningTreesTest extends TestCase {

  private static long children(final long[][] trees, final int max, final int n, final int remaining) {
    if (remaining == 0) {
      return n == 0 ? 1 : 0;
    }
    long count = 0;
    for (int first = 0; first <= n; ++first) {
      long valid = 0;
      for (int k = 0; k <= Math.min(first, max); ++k) {
        valid += trees[first][k];
      }
      if (valid != 0) {
        count += valid * children(trees, max, n - first, remaining - 1);
      }
    }
    return count;
  }

  public void testConvolution() {
    final int size = 14;
    for (final int max : new int[] {1, 2, 3, 5, size}) {
      final long[][] trees = new long[size + 1][size + 1];
      trees[0][0] = 1;
      final OrderedThinningTrees seq = new OrderedThinningTrees(max);
      assertEquals(Z.ONE, seq.total(0));
      for (int n = 1; n <= size; ++n) {
        long total = 0;
        for (int k = 1; k <= Math.min(n, max); ++k) {
          trees[n][k] = children(trees, k, n - k, k);
          assertEquals(Z.valueOf(trees[n][k]), seq.count(n, k));
          total += trees[n][k];
        }
        assertEquals(Z.valueOf(total), seq.total(n));
      }
    }
  }
}
