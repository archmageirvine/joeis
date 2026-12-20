package irvine.oeis.a033;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033678 Number of labeled Eulerian graphs with n nodes.
 * @author Sean A. Irvine
 */
public class A033678 extends CachedSequence {

  /** Construct the sequence. */
  public A033678() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(k).multiply(a(k)).shiftLeft((long) (k - n + 2) * (k - n + 1) / 2));
    }
    return Z.ONE.shiftLeft((long) (n - 2) * (n - 1) / 2).subtract(sum.divide(n));
  }
}
