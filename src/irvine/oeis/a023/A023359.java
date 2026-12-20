package irvine.oeis.a023;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A023359 Number of compositions (ordered partitions) of n into powers of 2.
 * @author Sean A. Irvine
 */
public class A023359 extends CachedSequence {

  /** Construct the sequence. */
  public A023359() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; 1 << k <= n; ++k) {
      sum = sum.add(a(n - (1L << k)));
    }
    return sum;
  }
}
