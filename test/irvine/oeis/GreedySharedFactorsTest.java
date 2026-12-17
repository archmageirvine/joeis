package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a352.A352768;
import irvine.oeis.a358.A358175;
import junit.framework.TestCase;

/**
 * Tests greedy selection for overlapping sets of primes and accumulated divisor sums.
 * @author Gregory Morse
 */
public class GreedySharedFactorsTest extends TestCase {

  public void testPairs() {
    final Sequence s = new A352768();
    for (final long k : new long[] {1, 2, 6, 4, 8, 10}) {
      assertEquals(Z.valueOf(k), s.next());
    }
  }

  public void testSums() {
    final Sequence s = new A358175();
    for (final long k : new long[] {1, 2, 3, 4, 5, 6, 8, 19}) {
      assertEquals(Z.valueOf(k), s.next());
    }
  }
}
