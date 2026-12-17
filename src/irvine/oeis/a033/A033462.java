package irvine.oeis.a033;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033462 Exponential (or "EXP") transform of squares A000290.
 * @author Sean A. Irvine
 */
public class A033462 extends CachedSequence {

  /** Construct the sequence. */
  public A033462() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      sum = sum.add(Binomial.binomial(n - 1, j - 1).multiply(j * (long) j).multiply(a(n - j)));
    }
    return sum;
  }
}
