package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test constant and sparse continued fractions.
 * @author Gregory Morse
 */
public class MonomialContinuedFractionTest extends TestCase {

  public void testCatalan() {
    final Sequence s = new MonomialContinuedFraction(j -> Z.ONE, j -> Z.ONE);
    for (int n = 0; n < 30; ++n) {
      assertEquals(Binomial.binomial(2 * n, n).divide(n + 1), s.next());
    }
  }

  public void testSparse() {
    final Sequence s = new MonomialContinuedFraction(j -> Z.NEG_ONE, j -> Z.TWO.pow(j - 1));
    for (final int v : new int[] {1, -1, 1, 0, -1, 1}) {
      assertEquals(Z.valueOf(v), s.next());
    }
  }
}
