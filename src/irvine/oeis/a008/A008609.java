package irvine.oeis.a008;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A008609 a(n) = n + max_{0 &lt;= i &lt;n} ((n-i)*a(i)), a(0) = 1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A008609 extends CachedSequence {

  private int mNext = 0;

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    if (n == 0) {
      return Z.ONE;
    }
    if (n > 10) {
      return a(n - 3).multiply(3).add(n);
    }
    Z best = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      best = best.max(a(k).multiply(n - k));
    }
    return best.add(n);
  }

  /** Construct the sequence. */
  public A008609() {
    super(0);
  }
}
