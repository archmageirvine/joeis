package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a205.A205497;
import junit.framework.TestCase;

/**
 * Tests the order-polynomial calculation against the big return statistic.
 * @author Gregory Morse
 */
public class ZigZagEulerianTest extends TestCase {

  private static void histogram(final int[] p, final int at, final int used, final int[] histogram) {
    if (at == p.length) {
      final int[] inverse = new int[p.length];
      for (int k = 0; k < p.length; ++k) {
        inverse[p[k]] = k;
      }
      int returns = 0;
      for (int k = 1; k < p.length; ++k) {
        if (inverse[k - 1] > inverse[k] + 1) {
          ++returns;
        }
      }
      ++histogram[returns];
      return;
    }
    for (int k = 0; k < p.length; ++k) {
      final int bit = 1 << k;
      if ((used & bit) == 0 && (at == 0 || (p[at - 1] < k) == ((at & 1) != 0))) {
        p[at] = k;
        histogram(p, at + 1, used | bit, histogram);
      }
    }
  }

  public void testBigReturns() {
    final A205497 zigzag = new A205497();
    for (int n = 1; n <= 8; ++n) {
      final int[] histogram = new int[n];
      histogram(new int[n], 0, 0, histogram);
      for (int k = 0; k < n; ++k) {
        assertEquals(Z.valueOf(histogram[k]), zigzag.a(n, k));
      }
    }
  }
}
