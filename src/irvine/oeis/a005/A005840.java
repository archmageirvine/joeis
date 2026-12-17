package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005840 Expansion of (1-x)*e^x/(2-e^x).
 * @author Sean A. Irvine
 */
public class A005840 extends CachedSequence {

  /** Construct the sequence. */
  public A005840() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z sum = Z.valueOf(1 - n);
    for (int k = 0; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k)));
    }
    return sum;
  }
}
