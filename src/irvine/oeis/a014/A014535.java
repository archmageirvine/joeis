package irvine.oeis.a014;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014535 Number of B-trees of order 3 with n leaves.
 * @author Sean A. Irvine
 */
public class A014535 extends CachedSequence {

  /** Construct the sequence. */
  public A014535() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return Z.valueOf(n);
    }
    Z sum = Z.ZERO;
    for (int k = (n + 2) / 3; k <= n / 2; ++k) {
      sum = sum.add(Binomial.binomial(k, 3L * k - n).multiply(a(k)));
    }
    return sum;
  }
}
