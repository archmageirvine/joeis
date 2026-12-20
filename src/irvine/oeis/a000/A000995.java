package irvine.oeis.a000;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A000995 Shifts left two terms under the binomial transform.
 * @author Sean A. Irvine
 */
public class A000995 extends CachedSequence {

  /** Construct the sequence. */
  public A000995() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 2;
    if (n <= 1) {
      return n == -2 || n == 0 ? Z.ZERO : Z.ONE;
    }
    Z sum = Z.valueOf(n);
    for (int k = 2; k <= n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k)));
    }
    return sum;
  }
}
