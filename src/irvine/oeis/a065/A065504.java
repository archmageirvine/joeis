package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A065504 a(n+1) = a(n) + n + the number of a(k)'s &lt;= n, 1 &lt;= k &lt;= n and a(1) = 1.
 * @author Sean A. Irvine
 */
public class A065504 extends CachedSequence {

  /** Construct the sequence. */
  public A065504() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    final Z previous = a(n - 1);
    int lo = 1;
    int hi = n;
    while (lo < hi) {
      final int mid = lo + (hi - lo) / 2;
      if (a(mid).compareTo(index) < 0) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    return previous.add(n + (long) lo - 2);
  }
}
