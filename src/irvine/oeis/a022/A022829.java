package irvine.oeis.a022;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A022829 a(n) = a([ .5 + n/2 ]) + a([ .5 + n/3 ]) + ... + a([ .5 + n/n ]).
 * @author Sean A. Irvine
 */
public class A022829 extends CachedSequence {

  /** Construct the sequence. */
  public A022829() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() + 1;
    if (n < 2) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= n; ++k) {
      sum = sum.add(a((2L * n + k) / (2L * k) - 1));
    }
    return sum;
  }
}
