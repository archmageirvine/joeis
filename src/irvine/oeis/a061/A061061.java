package irvine.oeis.a061;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A061061 Maximum number of 132 patterns in a permutation of 1,2,...,n.
 * @author Sean A. Irvine
 */
public class A061061 extends CachedSequence {

  /** Construct the sequence. */
  public A061061() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    Z max = Z.ZERO;
    for (int k = 0; k < n; ++k) {
      max = max.max(a(k + 1).add((k + 1) * ((long) (n - k) * (n - k - 1) / 2)));
    }
    return max;
  }
}
