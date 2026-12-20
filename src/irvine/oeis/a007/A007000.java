package irvine.oeis.a007;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005092;

/**
 * A007000 Number of partitions of n into Fibonacci parts (with 2 types of 1).
 * @author Sean A. Irvine
 */
public class A007000 extends CachedSequence {

  private final DirectSequence mSums = DirectSequence.create(new A005092());

  /** Construct the sequence. */
  public A007000() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(mSums.a(k).add(1).multiply(a(n - k)));
    }
    return sum.divide(n);
  }
}
