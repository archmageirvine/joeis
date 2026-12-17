package irvine.oeis.a050;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050353 Number of 5-level labeled linear rooted trees with n leaves.
 * @author Sean A. Irvine
 */
public class A050353 extends CachedSequence {

  /** Construct the sequence. */
  public A050353() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(Binomial.binomial(n, k).multiply(a(k)));
    }
    return sum.multiply(4).add(1);
  }
}
