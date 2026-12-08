package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for permutation window-sum peaks.
 * @author Gregory Morse
 */
public class PermutationWindowPeaksTest extends TestCase {

  private static void brute(final int[] a, final int pos, final int used, final int window, final long[] counts) {
    if (pos == a.length) {
      final int[] sums = new int[Math.max(0, a.length - window + 1)];
      for (int i = 0; i < sums.length; ++i) {
        for (int j = 0; j < window; ++j) {
          sums[i] += a[i + j];
        }
      }
      int peaks = 0;
      for (int i = 0; i < sums.length; ++i) {
        if ((i == 0 || sums[i] > sums[i - 1]) && (i + 1 == sums.length || sums[i] > sums[i + 1])) {
          ++peaks;
        }
      }
      ++counts[peaks];
    } else {
      for (int i = 0; i < a.length; ++i) {
        if ((used & (1 << i)) == 0) {
          a[pos] = i;
          brute(a, pos + 1, used | (1 << i), window, counts);
        }
      }
    }
  }

  public void testBruteForce() {
    for (int n = 0; n <= 8; ++n) {
      for (int window = 1; window <= n + 1; ++window) {
        final long[] counts = new long[n + 2];
        brute(new int[n], 0, 0, window, counts);
        for (int k = 0; k < counts.length; ++k) {
          assertEquals(Z.valueOf(counts[k]), PermutationWindowPeaks.count(n, window, k));
        }
      }
    }
  }
}
