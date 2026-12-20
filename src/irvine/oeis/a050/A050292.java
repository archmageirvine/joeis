package irvine.oeis.a050;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A050292 a(2*n) = 2*n - a(n), a(2*n+1) = 2*n + 1 - a(n) (for n &gt;= 0).
 * @author Sean A. Irvine
 */
public class A050292 extends CachedSequence {

  /** Construct the sequence. */
  public A050292() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ZERO;
    }
    return Z.valueOf(n).subtract(a(n / 2));
  }
}
