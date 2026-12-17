package irvine.oeis.a033;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033464 Logarithmic (or "LOG") transform of squares A000290.
 * @author Sean A. Irvine
 */
public class A033464 extends CachedSequence {

  /** Construct the sequence. */
  public A033464() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.add(1).intValueExact();
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(k).multiply(Z.valueOf(n - k).square()).multiply(a(k - 1)));
    }
    return Z.valueOf(n).square().subtract(sum.divide(n));
  }
}
