package irvine.oeis.a014;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014307 Expansion of the e.g.f. sqrt(exp(x) / (2 - exp(x))).
 * @author Sean A. Irvine
 */
public class A014307 extends CachedSequence {

  /** Construct the sequence. */
  public A014307() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.ONE;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).subtract(1).multiply(a(k)));
    }
    return sum;
  }
}
