package irvine.oeis.a029;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A029768 Number of increasing mobiles with n elements.
 * @author Sean A. Irvine
 */
public class A029768 extends CachedSequence {

  /** Construct the sequence. */
  public A029768() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return n == 0 ? Z.ZERO : Z.ONE;
    }
    Z sum = a(n - 1);
    for (int k = 1; k <= n - 2; ++k) {
      sum = sum.add(Binomial.binomial(n - 2, k).multiply(a(k).multiply(a(n - k))));
    }
    return sum;
  }
}
