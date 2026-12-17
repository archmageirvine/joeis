package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006696 a(n) = min_{k=1..n} (a(k-1) + 2^k*(n + a(n-k))); a(0) = 0.
 * @author Sean A. Irvine
 */
public class A006696 extends CachedSequence {

  /** Construct the sequence. */
  public A006696() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    Z m = a(n - 1).add(n).multiply2();
    for (int k = 2; k <= n; ++k) {
      m = m.min(a(k - 1).add(a(n - k).add(n).shiftLeft(k)));
    }
    return m;
  }
}
