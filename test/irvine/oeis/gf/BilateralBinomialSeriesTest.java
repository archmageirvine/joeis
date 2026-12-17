package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the defining bilateral identity by truncated multiplication.
 * @author Gregory Morse
 */
public class BilateralBinomialSeriesTest extends TestCase {

  public void testFirstDegree() {
    // At degree one the paired terms give c a(1) - (c+1)^2 + 1 = 0.
    for (int c = 1; c <= 6; ++c) {
      final Sequence seq = new BilateralBinomialSeries(c, 1, 1);
      assertEquals(Z.ONE, seq.next());
      assertEquals(Z.valueOf(c + 2), seq.next());
    }
  }

  public void testSquares() {
    // At x = 10^15, work modulo x^7, so only k = -2,...,6 matter.
    final Z x = Z.TEN.pow(15);
    final Z mod = x.pow(7);
    final Sequence seq = new BilateralBinomialSeries(2, true, 4, true);
    Z b = Z.ZERO;
    for (int j = 1; j <= 6; ++j) {
      b = b.add(seq.next().multiply2().multiply(x.pow(j)));
    }
    Z sum = Z.ONE;
    for (int k = 1; k <= 6; ++k) {
      sum = sum.add(x.pow(k).add(b).negate().modPow(Z.valueOf(k), mod));
    }
    for (int k = 1; k <= 2; ++k) {
      final Z inverse = Z.ONE.add(b.multiply(x.pow(k))).modInverse(mod);
      sum = sum.add(x.pow(k * k).multiply(inverse.negate().pow(k)));
    }
    assertEquals(Z.ONE.add(x.pow(4).subtract(x).multiply(4)), sum.mod(mod));
  }
}
