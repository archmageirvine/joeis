package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A002955 Number of (unordered, unlabeled) rooted trimmed trees with n nodes.
 * @author Sean A. Irvine
 */
public class A002955 extends CachedSequence {

  /** Construct the sequence. */
  public A002955() {
    super(1);
  }

  protected Z b(final int n) {
    return a(n).subtract(n == 2 ? 1 : 0);
  }

  private final CachedSequence mSum = new CachedSequence(1) {
    @Override
    protected Z compute(final Z index) {
      final int n = index.intValueExact();
      Z sum = Z.ZERO;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          sum = sum.add(b(d).multiply(d));
        }
      }
      return sum;
    }
  };

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n <= 1) {
      return n == 1 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      sum = sum.add(mSum.a(k).multiply(a(n - k)));
    }
    return sum.divide(n - 1);
  }
}
