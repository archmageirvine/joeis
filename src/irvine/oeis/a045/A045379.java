package irvine.oeis.a045;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045379 Expansion of e.g.f.: exp(4*z + exp(z) - 1).
 * @author Sean A. Irvine
 */
public class A045379 extends CachedSequence {

  /** Construct the sequence. */
  public A045379() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = a(n - 1).multiply(4);
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n - 1, k).multiply(a(k)));
    }
    return sum;
  }
}
