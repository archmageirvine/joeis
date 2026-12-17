package irvine.oeis.a055;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A055224 a(1) = 1, a(n) = number of a(k) with 1 &lt;= k &lt;= n-1 such that a(k) divides a(n-k).
 * @author Sean A. Irvine
 */
public class A055224 extends CachedSequence {

  /** Construct the sequence. */
  public A055224() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    // Fill the prefix iteratively for a first request at a large index.
    for (int j = values().size() + 1; j <= n; ++j) {
      a(j);
    }
    long cnt = 0;
    for (int k = 0; k < n; ++k) {
      if (a(n - k).intValueExact() % a(k + 1).intValueExact() == 0) {
        ++cnt;
      }
    }
    return Z.valueOf(cnt);
  }
}
