package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a000.A000290;
import junit.framework.TestCase;

/**
 * Test distinct part compositions against direct ordered enumeration.
 * @author Gregory Morse
 */
public class DistinctPartCompositionsTest extends TestCase {

  private long count(final int n, final int used, final boolean even) {
    if (n == 0) {
      return !even || (Integer.bitCount(used) & 1) == 0 ? 1 : 0;
    }
    long total = 0;
    for (int k = 1; k * k <= n; ++k) {
      if ((used & (1 << k)) == 0) {
        total += count(n - k * k, used | (1 << k), even);
      }
    }
    return total;
  }

  public void testSquares() {
    final Sequence all = new DistinctPartCompositions(new A000290().skip());
    final Sequence even = new DistinctPartCompositions(new A000290().skip(), k -> (k & 1) == 0);
    for (int n = 0; n <= 80; ++n) {
      assertEquals(Z.valueOf(count(n, 0, false)), all.next());
      assertEquals(Z.valueOf(count(n, 0, true)), even.next());
    }
  }
}
