package irvine.oeis.a008;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A008563 Coefficients of series arising in solution of Riccati equation y' = y^2 + x^2.
 * @author Sean A. Irvine
 */
public class A008563 extends CachedSequence {

  /** Construct the sequence. */
  public A008563() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.TWO;
    }
    Z sum = Z.ZERO;
    final long m = 4L * n + 2;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(m, 4L * k + 3).multiply(a(k + 1)).multiply(a(n - k)));
    }
    return sum;
  }
}
