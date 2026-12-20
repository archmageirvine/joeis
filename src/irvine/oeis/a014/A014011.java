package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A014011 Defined by a chi-inequality greedy algorithm.
 * @author Sean A. Irvine
 */
public class A014011 extends CachedSequence {

  /** Construct the sequence. */
  public A014011() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z res = Z.ZERO;
    final Z zn = Z.valueOf(n + 1);
    for (int k = 0; k < n; ++k) {
      res = res.max(zn.subtract(a(k + 1)).multiply(k + 2));
    }
    return res;
  }
}
