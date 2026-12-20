package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023358 Number of compositions into sums of cubes.
 * @author Sean A. Irvine
 */
public class A023358 extends CachedSequence {

  /** Construct the sequence. */
  public A023358() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k * k * k <= n; ++k) {
      sum = sum.add(a(n - (long) k * k * k));
    }
    return sum;
  }
}
