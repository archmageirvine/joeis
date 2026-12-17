package irvine.oeis.a019;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A019310 Number of words of length n (n &gt;= 1) over a two-letter alphabet having a minimal period of size n-1.
 * @author Sean A. Irvine
 */
public class A019310 extends CachedSequence {

  /** Construct the sequence. */
  public A019310() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n <= 2) {
      return n == 1 ? Z.ZERO : Z.TWO;
    }
    return a(n - 1).multiply2().signedAdd((n & 1) == 0, a((n + 1) / 2));
  }
}
