package irvine.oeis.a137;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A137396 Triangle read by rows: row n gives the coefficients in the expansion of the chromatic polynomial of the n-cycle graphs.
 * @author Gregory Morse
 */
public class A137396 extends BaseTriangle {
  /** Construct the sequence. */
  public A137396() {
    super(1, 1, 0, n -> n == 0 ? 1 : n + 2);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return Z.ZERO;
    }
    final Z base = Binomial.binomial(n, k).subtract(k == 1 ? 1 : 0);
    return ((n - k) & 1) == 0 ? base : base.negate();
  }
}
