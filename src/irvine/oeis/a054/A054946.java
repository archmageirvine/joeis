package irvine.oeis.a054;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A054946 Number of strongly connected labeled tournaments on n nodes.
 * @author Sean A. Irvine
 */
public class A054946 extends CachedSequence {

  /** Construct the sequence. */
  public A054946() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ONE.shiftLeft((long) n * (n - 1) / 2);
    for (int k = 1; k < n; ++k) {
      sum = sum.subtract(Binomial.binomial(n, k).multiply(a(k)).shiftLeft((long) (n - k) * (n - k - 1) / 2));
    }
    return sum;
  }
}
