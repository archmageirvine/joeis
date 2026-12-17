package irvine.oeis.a000;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A000997 From a differential equation.
 * @author Sean A. Irvine
 */
public class A000997 extends CachedSequence {

  /** Construct the sequence. */
  public A000997() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 3) {
      return n == 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n - 3; ++k) {
      sum = sum.add(Binomial.binomial(n - 3, k).multiply(a(k)));
    }
    return sum;
  }
}
