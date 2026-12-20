package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006495 Real part of (1 + 2*i)^n, where i is sqrt(-1).
 * @author Sean A. Irvine
 */
public class A006495 extends CachedSequence {

  /** Construct the sequence. */
  public A006495() {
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
      sum = sum.add(a(k - 1).multiply(a(n - k)));
    }
    return a(n - 1).multiply(4L * n + 5).subtract(sum.multiply(8));
  }
}
