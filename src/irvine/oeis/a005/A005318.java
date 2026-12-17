package irvine.oeis.a005;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A005318 Conway-Guy sequence: a(n + 1) = 2a(n) - a(n - floor( 1/2 + sqrt(2n) )).
 * @author Sean A. Irvine
 */
public class A005318 extends CachedSequence {

  /** Construct the sequence. */
  public A005318() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int j = values().size() + getOffset(); j < n; ++j) {
      a(j);
    }
    if (n <= 2) {
      return Z.valueOf(n);
    }
    return a(n - 1).multiply2().subtract(a(n - 1 - CR.HALF.add(CR.valueOf(2L * n - 2).sqrt()).floor().intValueExact()));
  }
}
